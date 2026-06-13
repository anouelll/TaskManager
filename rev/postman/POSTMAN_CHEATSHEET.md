# ⚡ Postman Cheat Sheet - Quick Reference

## 🚀 Test en 3 minutes

### Étape 1: Auth (30 sec)
```
POST /auth/register
{
  "name": "Test",
  "email": "test@test.com",
  "password": "Pass123!",
  "role": "USER"
}
→ 200 OK ✓

POST /auth/login
{
  "email": "test@test.com",
  "password": "Pass123!"
}
→ Copier preAuthToken

POST /auth/verify-otp
{
  "preAuthToken": "{{preAuthToken}}",
  "otp": "123456"
}
→ Copier accessToken ⭐
```

### Étape 2: Create Customer (30 sec)
```
POST /customers
Header: Authorization Bearer {{accessToken}}
{
  "name": "Jane",
  "email": "jane@test.com",
  "password": "Pass456!",
  "role": "USER"
}
→ Copier customerId
```

### Étape 3: Create Task (30 sec)
```
POST /tasks/create
Header: Authorization Bearer {{accessToken}}
{
  "title": "My Task",
  "description": "Test task",
  "taskStatus": "TODO",
  "priority": "HIGH",
  "customerId": {{customerId}},
  "dueDate": "2026-12-31"
}
→ Copier taskId
```

### Étape 4: Verify Data (30 sec)
```
GET /tasks
Header: Authorization Bearer {{accessToken}}
→ Voir la task créée ✓

GET /customers
Header: Authorization Bearer {{accessToken}}
→ Voir le customer ✓

GET /tasks/{{taskId}}
Header: Authorization Bearer {{accessToken}}
→ Détails de la task ✓
```

---

## 📋 Tous les endpoints (Quick)

| Méthode | URL | Endpoint | Auth | Notes |
|---------|-----|----------|------|-------|
| POST | /auth | /register | ❌ | Créer compte |
| POST | /auth | /login | ❌ | OTP challenge |
| POST | /auth | /verify-otp | ❌ | Récupère JWT |
| GET | / | /customers | ✅ | Lister tous |
| POST | / | /customers | ✅ | Créer customer |
| PUT | /{id} | /customers/{id} | ✅ | Modifier |
| DELETE | /{id} | /customers/{id} | ✅ | Supprimer |
| GET | /{id}/tasks | /customers/{customerId}/tasks | ✅ | Tasks du customer |
| GET | / | /tasks | ✅ | Lister tous |
| POST | /create | /tasks/create | ✅ | Créer task |
| GET | /{id} | /tasks/{id} | ✅ | Détails |
| PUT | /{id} | /tasks/{id} | ✅ | Modifier |
| DELETE | /{id} | /tasks/{id} | ✅ | Supprimer |
| GET | /search | /tasks/search | ✅ | Rechercher |

---

## 🎯 Codes réponse

| Code | Signification | Quand |
|------|---------------|-------|
| 200 | OK | GET, PUT, recherche réussie |
| 201 | Created | POST (création resource) |
| 204 | No Content | DELETE réussi |
| 400 | Bad Request | Données invalides |
| 401 | Unauthorized | Token manquant/invalide |
| 404 | Not Found | Resource inexistante |
| 500 | Server Error | Bug backend |

---

## 🔐 Auth Workflow

```
1. Register (email, password)
   ↓
2. Login (email, password) → preAuthToken
   ↓
3. Verify OTP (preAuthToken, code) → accessToken (JWT)
   ↓
4. Toutes autres requêtes avec: Authorization: Bearer {{accessToken}}
```

---

## 🏗️ Structure JSON

### Request: Create Task
```json
{
  "title": "string",
  "description": "string",
  "taskStatus": "TODO|IN_PROGRESS|COMPLETED",
  "priority": "LOW|MEDIUM|HIGH",
  "customerId": 1,
  "dueDate": "YYYY-MM-DD"
}
```

### Response: Task
```json
{
  "id": 1,
  "title": "...",
  "description": "...",
  "taskStatus": "TODO",
  "priority": "HIGH",
  "customerId": 1
}
```

---

## 🔍 Search Query (Examples)

```
GET /tasks/search?status=IN_PROGRESS
GET /tasks/search?priority=HIGH
GET /tasks/search?status=TODO&priority=MEDIUM
GET /tasks/search?dueDate=2026-06-15
GET /tasks/search?status=COMPLETED&page=0&size=5
```

---

## ❌ Erreurs courantes

| Erreur | Cause | Solution |
|--------|-------|----------|
| 401 Unauthorized | Token manquant/expiré | Refaire Login→OTP |
| 400 Bad Request | Email duplicate | Utiliser autre email |
| 404 Not Found | ID inexistant | Créer la resource avant |
| "AUTHENTICATION_FAILED" | Credentials invalides | Vérifier email/password |
| "Invalid OTP" | Code incorrect | OTP = "123456" en dev |

---

## 💾 Variables rapides

| Variable | Valeur | Source |
|----------|--------|--------|
| baseUrl | http://localhost:8088 | Configuration |
| accessToken | eyJ... | 1.3 - Verify OTP |
| preAuthToken | eyJ... | 1.2 - Login |
| customerId | 1 | 2.2 - Create Customer |
| taskId | 1 | 3.2 - Create Task |

---

## 🧪 Test Flow Diagram

```
┌─────────────────┐
│   Register      │
│  (1.1)          │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│   Login         │──→ preAuthToken
│  (1.2)          │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│  Verify OTP     │──→ accessToken ⭐
│  (1.3)          │
└────────┬────────┘
         │
         ├─────────────┬──────────────┐
         │             │              │
         ▼             ▼              ▼
    CUSTOMERS      TASKS          SEARCH
     2.1-2.5      3.1-3.6          3.5
```

---

## 🎯 Success Checklist

- ✅ Status 200/201/204
- ✅ Response contient les données
- ✅ Variables auto-remplies
- ✅ Timestamps (createdAt, updatedAt)
- ✅ IDs générés correctement
- ✅ Énumérations valides

---

## 🚀 Commands rapides (Terminal)

```bash
# Tester healthcheck
curl http://localhost:8088/

# Tester sans auth (doit retourner 401)
curl http://localhost:8088/tasks

# Vérifier les logs
tail -f /path/to/logs

# Redémarrer app
pkill -f spring-boot:run
mvn spring-boot:run
```

---

## 📊 Performance Notes

- ⏱️ Register: ~200ms
- ⏱️ Login: ~300ms (2FA flow)
- ⏱️ Verify OTP: ~150ms
- ⏱️ GET /tasks: ~100ms
- ⏱️ Search: ~50-200ms (selon données)

---

## 🔗 API Base URLs

```
Dev:  http://localhost:8088
Staging: https://staging.rev-app.com
Prod: https://api.rev-app.com
```

---

**Dernière mise à jour:** 2026-05-20  
**Endpoints:** 14 tests  
**Coverage:** 100% API endpoints
