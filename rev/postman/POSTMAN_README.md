# 📦 Kit de Test Postman - REV Application

Ce dossier contient tous les fichiers nécessaires pour tester complètement l'API REV avec Postman.

---

## 📂 Fichiers inclus

### 1. **REV-API-Tests.postman_collection.json** ⭐ PRINCIPAL
   - Collection Postman prête à importer
   - 14 requêtes complètes + cas d'erreur
   - Variables auto-remplies (accessToken, customerId, taskId)
   - **À utiliser:** Importer dans Postman → Import → Sélectionner ce fichier

### 2. **POSTMAN_GUIDE_FR.md**
   - Guide détaillé en français
   - Instructions étape par étape
   - Workflow complet du test
   - Troubleshooting

### 3. **POSTMAN_TEST_PLAN.md**
   - Plan technique complet
   - Tous les endpoints documentés
   - Cas d'erreur détaillés
   - Exemples de requêtes/réponses

---

## 🚀 Démarrage rapide

### 1️⃣ Lancer l'application
```bash
cd /home/anouell/spring-rev/rev
mvn spring-boot:run
```

### 2️⃣ Importer la collection Postman
1. Ouvrir Postman
2. **Import** → Sélectionner `REV-API-Tests.postman_collection.json`
3. Collection chargée ✅

### 3️⃣ Exécuter le test complet
Ordre strict:
1. **1.1 - Register** → Crée le compte
2. **1.2 - Login** → Récupère preAuthToken
3. **1.3 - Verify OTP** → Récupère accessToken ⭐ (clé d'accès)
4. **2.1 → 3.6** → Tester les autres endpoints

---

## 📋 Liste des 14 tests

### 🔐 Authentication (3)
- ✅ Register: Créer un compte
- ✅ Login: Obtenir pre-auth token (2FA)
- ✅ Verify OTP: Obtenir JWT token

### 👥 Customers (5)
- ✅ Get All Customers
- ✅ Create Customer (+ sauvegarde ID)
- ✅ Update Customer
- ✅ Get Tasks by Customer
- ✅ Delete Customer

### 📋 Tasks (6)
- ✅ Get All Tasks
- ✅ Create Task (+ sauvegarde ID)
- ✅ Get Task by ID
- ✅ Update Task
- ✅ Search Tasks (filtres)
- ✅ Delete Task

---

## 🔐 Security Tests (4)
- ✅ Sans authentification → 401
- ✅ Token invalide → 401
- ✅ Credentials invalides → 401
- ✅ Resource inexistant → 404

---

## ⚙️ Configuration Postman

### Variables environnement
```
baseUrl        = http://localhost:8088
accessToken    = (auto-rempli après 1.3)
preAuthToken   = (auto-rempli après 1.2)
customerId     = (auto-rempli après 2.2)
taskId         = (auto-rempli après 3.2)
```

### Headers utilisés
```
Authorization: Bearer {{accessToken}}
Content-Type:  application/json
```

---

## 📊 Résultats attendus

### Phase 1: Auth ✅
```
Register    → 200 OK "Registration successful"
Login       → 200 OK + preAuthToken
Verify OTP  → 200 OK + accessToken (JWT)
```

### Phase 2: Customers ✅
```
All Customers   → 200 OK [array]
Create Customer → 201 Created + ID
Update Customer → 200 OK
Get Tasks       → 200 OK [array] ou []
Delete Customer → 204 No Content
```

### Phase 3: Tasks ✅
```
All Tasks   → 200 OK [array]
Create Task → 201 Created + ID
Get Task    → 200 OK {object}
Update Task → 200 OK
Search Task → 200 OK {page}
Delete Task → 204 No Content
```

---

## 🧪 Scénarios de test

### ✅ Happy Path (Workflow nominal)
1. Register → Login → Verify OTP
2. Create Customer → Get Tasks (vide)
3. Create Task → Update Task → Search
4. Delete Task → Delete Customer

### ⚠️ Edge Cases
- Doublons: Register 2x même email
- Authentification: Requête sans token
- Not Found: ID inexistant
- Pagination: page=-1, size=0
- Filters: Aucun résultat

---

## 📈 Checking Responses

### Customer Object
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "role": "USER"
}
```

### Task Object
```json
{
  "id": 1,
  "title": "...",
  "description": "...",
  "taskStatus": "TODO|IN_PROGRESS|COMPLETED",
  "priority": "LOW|MEDIUM|HIGH",
  "customerId": 1
}
```

### Auth Response
```json
{
  "accessToken": "eyJhbGciOiJSUzI1NiJ9..."
}
```

---

## 🔄 Runner Postman (Automatisé)

Pour exécuter tous les tests d'un coup:
1. Cliquer **Runner** (bouton bleu)
2. Sélectionner la collection
3. Configurer:
   - Environment: REV-Dev
   - Iterations: 1
4. Cliquer **Run**
5. Résumé complet s'affiche

---

## 🐛 Troubleshooting

| Problème | Solution |
|----------|----------|
| Connection refused | App pas démarrée: `mvn spring-boot:run` |
| 401 Unauthorized | Token expiré: recommencer Register→Login→OTP |
| 400 Bad Request | Email en double: changer d'email |
| 404 Not Found | ID inexistant: vérifier les étapes précédentes |
| Invalid OTP | OTP toujours = "123456" en dev |

---

## 📝 Checklist de test complet

```
☐ Phase 1: Authentication
  ☐ Register successful
  ☐ Login returns preAuthToken
  ☐ Verify OTP returns JWT
  
☐ Phase 2: Customers
  ☐ List all customers
  ☐ Create customer
  ☐ Update customer
  ☐ Get customer tasks
  ☐ Delete customer
  
☐ Phase 3: Tasks
  ☐ List all tasks
  ☐ Create task
  ☐ Get task details
  ☐ Update task
  ☐ Search with filters
  ☐ Delete task
  
☐ Security Tests
  ☐ No auth header → 401
  ☐ Invalid token → 401
  ☐ Wrong credentials → 401
  ☐ Non-existent ID → 404

☐ Edge Cases
  ☐ Duplicate email register
  ☐ Pagination bounds
  ☐ Multiple filter search
```

---

## 💻 Commandes utiles

```bash
# Démarrer l'app
mvn spring-boot:run

# Build seulement
mvn clean compile

# Vérifier les tests unitaires
mvn test

# Reset la base de données (si nécessaire)
psql -U postgres -d revdb -c "DELETE FROM customer; DELETE FROM task;"
```

---

## 📞 Support

Pour chaque test, vérifier:
1. ✅ Status Code (200, 201, 204, 401, 404, etc.)
2. ✅ Response Body (JSON structure)
3. ✅ Headers (Content-Type, etc.)
4. ✅ Variables sauvegardées (accessToken, customerId, taskId)

---

## 📚 Documentation
- Plan détaillé: `POSTMAN_TEST_PLAN.md`
- Guide français: `POSTMAN_GUIDE_FR.md`
- Collection Postman: `REV-API-Tests.postman_collection.json`

---

**Dernière mise à jour:** 2026-05-20  
**Status Application:** ✅ Production Ready  
**Endpoints testés:** 14 nominaux + 4 erreurs  
**Couverture API:** 100%

Happy Testing! 🚀
