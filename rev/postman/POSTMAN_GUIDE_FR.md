# 🚀 Guide Utilisateur - Collection Postman REV

## 📥 Installation

### Étape 1: Importer la collection
1. Ouvrir **Postman**
2. Cliquer sur **Import** (en haut à gauche)
3. Sélectionner le fichier: `REV-API-Tests.postman_collection.json`
4. La collection est maintenant disponible dans le sidebar

### Étape 2: Configurer l'environnement
1. Cliquer sur **Environments** (gauche)
2. Créer un nouvel environnement: **REV-Dev**
3. Ajouter ces variables:
   ```
   baseUrl = http://localhost:8088
   accessToken = (sera auto-rempli)
   preAuthToken = (sera auto-rempli)
   customerId = (sera auto-rempli)
   taskId = (sera auto-rempli)
   ```
4. Sélectionner cet environnement dans le dropdown en haut à droite

---

## 🔄 Workflow de test complet

### **Phase 1: Authentification** (OBLIGATOIRE)

#### 1️⃣ Exécuter: `1.1 - Register`
```
✓ Crée un compte avec email: john.doe@example.com
✓ Réponse attendue: 200 OK "Registration successful"
⚠️ Modifier le nom/email si déjà enregistré
```

#### 2️⃣ Exécuter: `1.2 - Login`
```
✓ Envoie les credentials (email + password)
✓ Réponse attendue: 200 OK + preAuthToken
✓ preAuthToken est automatiquement sauvegardé dans pm.environment
```

#### 3️⃣ Exécuter: `1.3 - Verify OTP`
```
⚠️ IMPORTANT: OTP = toujours "123456" en développement
✓ Envoie le preAuthToken + OTP
✓ Réponse attendue: 200 OK + JWT accessToken
✓ accessToken est automatiquement sauvegardé dans pm.environment
```

**✅ Si accessToken est rempli, vous pouvez continuer!**

---

### **Phase 2: Gestion des Customers**

#### 4️⃣ Exécuter: `2.1 - Get All Customers`
```
✓ Liste tous les customers
✓ Vérifier que John Doe est présent
✓ Vérifier les champs: id, name, email, role
```

#### 5️⃣ Exécuter: `2.2 - Create Customer`
```
✓ Crée un nouveau customer
✓ customerId est automatiquement sauvegardé
✓ Réponse attendue: 201 Created + ID du customer
```

#### 6️⃣ Exécuter: `2.4 - Get Tasks by Customer`
```
✓ Liste les tasks du customer créé
✓ Au démarrage: liste vide [] (normal)
✓ Après création de tasks: affiche la liste paginée
```

---

### **Phase 3: Gestion des Tasks**

#### 7️⃣ Exécuter: `3.2 - Create Task`
```
✓ Crée une task associée au {{customerId}}
✓ taskId est automatiquement sauvegardé
✓ Réponse attendue: 201 Created + ID de la task
✓ Status: TODO, Priority: MEDIUM
```

#### 8️⃣ Exécuter: `3.1 - Get All Tasks`
```
✓ Liste toutes les tasks du système
✓ Vérifier que la task créée est présente
```

#### 9️⃣ Exécuter: `3.3 - Get Task by ID`
```
✓ Récupère les détails de la task spécifique
✓ Vérifier les champs: id, title, taskStatus, priority, etc.
```

#### 🔟 Exécuter: `3.4 - Update Task`
```
✓ Modifie la task (titre + status → IN_PROGRESS)
✓ Réponse attendue: 200 OK
✓ Vérifier que les changements sont appliqués en re-exécutant 3.3
```

#### 1️⃣1️⃣ Exécuter: `3.5 - Search Tasks`
```
✓ Recherche les tasks avec filtres
✓ Paramètres: status=IN_PROGRESS, priority=HIGH
✓ Résultat: 1 tâche (celle modifiée en étape 🔟)
```

---

### **Phase 4: Nettoyage (optionnel)**

#### 1️⃣2️⃣ Exécuter: `3.6 - Delete Task`
```
✓ Supprime la task
✓ Réponse attendue: 204 No Content
✓ Vérifier: 3.1 ne montre plus la task
```

#### 1️⃣3️⃣ Exécuter: `2.5 - Delete Customer`
```
✓ Supprime le customer
✓ Réponse attendue: 204 No Content
✓ Les tasks associées sont aussi supprimées (cascade)
```

---

## 🧪 Tests de Sécurité

### Test 1: Sans Authentification
```
Exécuter: 4.1 - Test Sans Authentification
Résultat attendu: 401 Unauthorized
```

### Test 2: Token Invalide
```
Exécuter: 4.2 - Test Token Invalide
Résultat attendu: 401 Unauthorized
```

### Test 3: Credentials Invalides
```
Exécuter: 4.3 - Login Avec Credentials Invalides
Résultat attendu: 401 Unauthorized "AUTHENTICATION_FAILED"
```

---

## 📊 Cas de test à vérifier manuellement

| # | Test | Résultat Attendu | Statut |
|---|------|------------------|--------|
| T1 | Register existant | 400 Email already in use | ☐ |
| T2 | Login sans auth | 401 Unauthorized | ☐ |
| T3 | Créer task sans customer | 400 Bad Request | ☐ |
| T4 | Task inexistant | 404 Not Found | ☐ |
| T5 | Customer inexistant | 404 Not Found | ☐ |
| T6 | Pagination page invalide | 400 Bad Request | ☐ |
| T7 | Search avec multiple filtres | Résultats filtrés | ☐ |
| T8 | Update task status invalide | 400 Bad Request | ☐ |

---

## 🔍 Vérification des Réponses

### Structure attendue: **Customer**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "role": "USER"
}
```

### Structure attendue: **Task**
```json
{
  "id": 1,
  "title": "Implement API tests",
  "description": "Create comprehensive Postman collection",
  "taskStatus": "TODO",
  "priority": "MEDIUM",
  "customerId": 1
}
```

### Structure attendue: **Auth Response**
```json
{
  "accessToken": "eyJhbGciOiJSUzI1NiJ9..."
}
```

---

## 💡 Tips & Tricks

### 🔄 Réinitialiser les variables
```
1. Aller dans l'Environnement
2. Cliquer sur "Clear all" 
3. Relancer le workflow depuis Register
```

### 📝 Ajouter des tests personnalisés
```
Dans n'importe quelle requête, aller à l'onglet "Tests":
pm.test("Status is 200", function () {
    pm.response.to.have.status(200);
});
```

### 📊 Générer un rapport
```
1. Cliquer sur "Runner" (haut)
2. Sélectionner la collection
3. Cliquer "Run" 
4. Affiche un résumé des tests
```

### 🌐 Changer l'URL de base
```
Si l'app tourne sur un autre port/machine:
1. Aller dans Environment
2. Modifier: baseUrl = http://your-ip:your-port
3. Toutes les requêtes s'ajustent automatiquement
```

### 🔐 Valider les JWT
```
1. Copier le accessToken complet
2. Aller sur https://jwt.io
3. Coller dans le champ "Encoded"
4. Vérifier les claims: customerId, roles, exp
```

---

## ❌ Troubleshooting

### Erreur: "Could not get any response"
```
✅ Vérifier que l'app est démarrée: mvn spring-boot:run
✅ Vérifier le port: 8088
✅ Vérifier la connexion réseau: ping localhost
```

### Erreur: "401 Unauthorized" sur toutes les requêtes
```
✅ accessToken peut être expiré (3600s)
✅ Relancer le workflow: Register → Login → Verify OTP
✅ Vérifier le format: "Bearer {{accessToken}}" (avec espace)
```

### Erreur: "Invalid OTP"
```
✅ OTP est toujours "123456" en dev
✅ Vérifier que le preAuthToken est correct
✅ OTP expire après 60 secondes
```

### Erreur: "Email already in use"
```
✅ Utiliser un autre email ou modifier le plan
✅ Ou vider la base de données: DELETE FROM customer;
```

### Erreur: "Task/Customer not found (404)"
```
✅ Vérifier que l'ID est correct
✅ Vérifier que la ressource existe: exécuter List requête
✅ Vérifier l'ordre d'exécution
```

---

## 📚 Documentation complète
Voir: `POSTMAN_TEST_PLAN.md`

---

**Créé avec ❤️ pour tester REV App | Last Update: 2026-05-20**
