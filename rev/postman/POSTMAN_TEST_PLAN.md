# 📋 Plan de Test Postman - Application REV

## 🎯 Vue d'ensemble
Plan complet pour tester tous les endpoints avec authentification 2FA, gestion des customers et des tasks.

---

## 📊 Endpoints à tester

### **1️⃣ AUTHENTICATION (3 tests)**

#### 1.1 - Register: Créer un compte
```
Method: POST
URL: http://localhost:8088/auth/register
Headers: Content-Type: application/json

Body (JSON):
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "SecurePassword123!",
  "role": "USER"
}

Expected Response: 200 OK
{
  "message": "Registration successful"
}

Error Cases:
- Email already exists: 400 Bad Request "Email already in use"
- Invalid email format: 400 Bad Request
- Weak password: 400 Bad Request
```

#### 1.2 - Login: Initier l'authentification 2FA
```
Method: POST
URL: http://localhost:8088/auth/login
Headers: Content-Type: application/json

Body (JSON):
{
  "email": "john.doe@example.com",
  "password": "SecurePassword123!"
}

Expected Response: 200 OK
{
  "preAuthToken": "eyJhbGc..."
}

⚠️ SAVE preAuthToken pour 1.3

Error Cases:
- Email/password invalid: 401 Unauthorized "AUTHENTICATION_FAILED"
- User not found: 401 Unauthorized
- Bad credentials: 401 Unauthorized
```

#### 1.3 - Verify OTP: Compléter l'authentification
```
Method: POST
URL: http://localhost:8088/auth/verify-otp
Headers: Content-Type: application/json

Body (JSON):
{
  "preAuthToken": "{{preAuthToken}}",
  "otp": "123456"
}

Expected Response: 200 OK
{
  "accessToken": "eyJhbGciOiJSUzI1NiJ9..."
}

⚠️ SAVE accessToken pour les requêtes suivantes

Error Cases:
- Invalid OTP: 401 Unauthorized "Invalid OTP"
- Expired pre-auth token: 401 Unauthorized
- Too many attempts (>3): 401 Unauthorized
- Pre-auth token not found: 401 Unauthorized
```

---

### **2️⃣ CUSTOMERS (5 tests)**

#### 2.1 - Get All Customers
```
Method: GET
URL: http://localhost:8088/customers
Headers: 
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Expected Response: 200 OK
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "role": "USER"
  },
  ...
]

Error Cases:
- No Authorization header: 401 Unauthorized
- Invalid JWT: 401 Unauthorized
- Expired token: 401 Unauthorized
```

#### 2.2 - Create Customer
```
Method: POST
URL: http://localhost:8088/customers
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Body (JSON):
{
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "password": "AnotherPassword456!",
  "role": "ADMIN"
}

Expected Response: 201 Created
{
  "id": 2,
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "role": "ADMIN"
}

⚠️ SAVE customerId pour les requêtes suivantes

Error Cases:
- Email duplicate: 400 Bad Request
- Missing required fields: 400 Bad Request
- Invalid role: 400 Bad Request
```

#### 2.3 - Update Customer
```
Method: PUT
URL: http://localhost:8088/customers/{{customerId}}
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Body (JSON):
{
  "name": "Jane Doe Updated",
  "email": "jane.updated@example.com",
  "password": "UpdatedPassword789!",
  "role": "USER"
}

Expected Response: 200 OK
{
  "id": 2,
  "name": "Jane Doe Updated",
  "email": "jane.updated@example.com",
  "role": "USER"
}

Error Cases:
- Customer not found: 404 Not Found
- Invalid customer ID: 400 Bad Request
```

#### 2.4 - Get Tasks by Customer
```
Method: GET
URL: http://localhost:8088/customers/{{customerId}}/tasks?page=0&size=10
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Expected Response: 200 OK
[
  {
    "id": 1,
    "title": "Implement login",
    "description": "2FA authentication",
    "taskStatus": "IN_PROGRESS",
    "priority": "HIGH",
    "customerId": 2
  },
  ...
]

Query Parameters:
- page: numéro de page (défaut: 0)
- size: taille de la page (défaut: 10)
```

#### 2.5 - Delete Customer
```
Method: DELETE
URL: http://localhost:8088/customers/{{customerId}}
Headers:
  Authorization: Bearer {{accessToken}}

Expected Response: 204 No Content

Error Cases:
- Customer not found: 404 Not Found
- Customer has tasks: May cascade delete tasks (vérifier config)
```

---

### **3️⃣ TASKS (6 tests)**

#### 3.1 - Get All Tasks
```
Method: GET
URL: http://localhost:8088/tasks
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Expected Response: 200 OK
[
  {
    "id": 1,
    "title": "Setup database",
    "description": "PostgreSQL 16",
    "taskStatus": "COMPLETED",
    "priority": "HIGH",
    "customerId": 1
  },
  ...
]
```

#### 3.2 - Create Task
```
Method: POST
URL: http://localhost:8088/tasks/create
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Body (JSON):
{
  "title": "Implement API tests",
  "description": "Create comprehensive Postman collection",
  "taskStatus": "TODO",
  "priority": "MEDIUM",
  "customerId": 2,
  "dueDate": "2026-06-15"
}

Expected Response: 201 Created
{
  "id": 3,
  "title": "Implement API tests",
  "description": "Create comprehensive Postman collection",
  "taskStatus": "TODO",
  "priority": "MEDIUM",
  "customerId": 2,
  "dueDate": "2026-06-15",
  "createdAt": "2026-05-20T13:05:00",
  "updatedAt": "2026-05-20T13:05:00"
}

⚠️ SAVE taskId pour les requêtes suivantes

Error Cases:
- Missing required fields: 400 Bad Request
- Invalid customer ID: 400 Bad Request
- Invalid taskStatus: 400 Bad Request
```

#### 3.3 - Get Task by ID
```
Method: GET
URL: http://localhost:8088/tasks/{{taskId}}
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Expected Response: 200 OK
{
  "id": 3,
  "title": "Implement API tests",
  "description": "Create comprehensive Postman collection",
  "taskStatus": "TODO",
  "priority": "MEDIUM",
  "customerId": 2
}

Error Cases:
- Task not found: 404 Not Found
```

#### 3.4 - Update Task
```
Method: PUT
URL: http://localhost:8088/tasks/{{taskId}}
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Body (JSON):
{
  "title": "Implement API tests - UPDATED",
  "description": "Create comprehensive Postman collection with all edge cases",
  "taskStatus": "IN_PROGRESS",
  "priority": "HIGH",
  "customerId": 2,
  "dueDate": "2026-06-20"
}

Expected Response: 200 OK
{
  "id": 3,
  "title": "Implement API tests - UPDATED",
  "description": "Create comprehensive Postman collection with all edge cases",
  "taskStatus": "IN_PROGRESS",
  "priority": "HIGH",
  "customerId": 2,
  "dueDate": "2026-06-20",
  "updatedAt": "2026-05-20T13:10:00"
}

Error Cases:
- Task not found: 404 Not Found
- Invalid status change: 400 Bad Request
```

#### 3.5 - Search Tasks
```
Method: GET
URL: http://localhost:8088/tasks/search?status=IN_PROGRESS&priority=HIGH&dueDate=2026-06-20&page=0&size=10
Headers:
  Authorization: Bearer {{accessToken}}
  Content-Type: application/json

Query Parameters (all optional):
- status: IN_PROGRESS, COMPLETED, TODO
- priority: LOW, MEDIUM, HIGH
- dueDate: YYYY-MM-DD
- page: numéro de page (défaut: 0)
- size: taille de la page (défaut: 10)

Expected Response: 200 OK
{
  "content": [
    {
      "id": 3,
      "title": "Implement API tests - UPDATED",
      "taskStatus": "IN_PROGRESS",
      "priority": "HIGH",
      ...
    }
  ],
  "pageable": {...},
  "totalElements": 1,
  "totalPages": 1
}

Test Cases:
- Search par status seul
- Search par priority seul
- Search combiné (status + priority)
- Search avec pagination
```

#### 3.6 - Delete Task
```
Method: DELETE
URL: http://localhost:8088/tasks/{{taskId}}
Headers:
  Authorization: Bearer {{accessToken}}

Expected Response: 204 No Content

Error Cases:
- Task not found: 404 Not Found
```

---

## 🔐 Security Tests

### 4.1 - Test sans authentification
```
Method: GET
URL: http://localhost:8088/tasks
(No Authorization header)

Expected Response: 401 Unauthorized
```

### 4.2 - Test avec token expiré
```
Method: GET
URL: http://localhost:8088/tasks
Headers:
  Authorization: Bearer eyJhbGciOiJSUzI1NiJ9...INVALID_TOKEN

Expected Response: 401 Unauthorized
```

### 4.3 - Test avec mauvais rôle
```
- Créer un customer avec rôle USER
- Vérifier les permissions d'accès selon les rôles
- Tester les restrictions par rôle
```

---

## 📝 Cas d'erreur à tester

| Cas | Endpoint | Expected Code | Description |
|-----|----------|---------------|-------------|
| Email invalide | /auth/register | 400 | Format email incorrect |
| Email duppliqué | /auth/register | 400 | Email déjà utilisé |
| OTP invalide | /auth/verify-otp | 401 | Code OTP incorrect |
| Token expiré | /tasks | 401 | JWT expiré |
| Customer not found | /customers/{id} | 404 | ID inexistant |
| Task not found | /tasks/{id} | 404 | ID inexistant |
| Invalid request body | /tasks/create | 400 | Champs manquants |
| Unauthorized | /tasks | 401 | Pas de token |

---

## 🧪 Workflow de test complet

```
1. Register → email: test@example.com, password: Test123!
2. Login → Récupérer preAuthToken
3. Verify OTP → Récupérer accessToken (JWT)
4. Create Customer → Récupérer customerId
5. Get All Customers → Vérifier la liste
6. Create Task → Récupérer taskId, associer au customerId
7. Get Tasks by Customer → Vérifier filtrage
8. Update Task → Changer status à IN_PROGRESS
9. Search Tasks → Filtrer par status IN_PROGRESS
10. Get Task by ID → Vérifier les détails
11. Delete Task → Vérifier suppression
12. Delete Customer → Vérifier cascade
```

---

## 🔄 Variables Postman à utiliser

```
{{baseUrl}} = http://localhost:8088
{{accessToken}} = JWT reçu de verify-otp
{{preAuthToken}} = Token reçu de login
{{customerId}} = ID du customer créé
{{taskId}} = ID de la task créée
```

---

## ⚠️ Points importants

✅ **Ordre de test:** Toujours faire Register → Login → Verify OTP avant les autres tests
✅ **Headers obligatoires:** Authorization Bearer + Content-Type application/json
✅ **Timeout:** Configurer 5-10 secondes par requête
✅ **Tests répétés:** Tester les cas d'erreur et les cas nominaux
✅ **Logs:** Vérifier les logs backend pour les erreurs détaillées
✅ **Cache:** Vider le cache Redis entre les tests si problèmes
