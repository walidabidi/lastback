# Assurance API — Spring Boot + MySQL + Docker + Swagger

## 🚀 Démarrage rapide

```bash
# 1. Build et démarrer tous les services
docker compose build
docker compose up -d

# 2. Vérifier que tout tourne
docker compose ps
docker compose logs -f app
```

## 🌐 URLs

| Service     | URL                                        |
|-------------|---------------------------------------------|
| API         | http://localhost:8090                        |
| Swagger UI  | http://localhost:8090/swagger-ui.html        |
| OpenAPI JSON| http://localhost:8090/api-docs              |
| MySQL       | localhost:3307 (user: root / pass: root)    |

## 🔐 Authentification

### 1. Créer un compte Admin (première fois)
```json
POST /api/auth/signup
{
  "cin": 12345678,
  "nom": "Admin",
  "prenom": "Super",
  "username": "admin",
  "password": "admin123",
  "role": ["Admin"]
}
```

### 2. Se connecter
```json
POST /api/auth/signin
{
  "username": "admin",
  "password": "admin123"
}
```
→ Copier le `token` retourné

### 3. Dans Swagger : cliquer "Authorize" → saisir `Bearer <token>`

## 🐛 Bugs corrigés

| # | Fichier | Problème | Correction |
|---|---------|----------|------------|
| 1 | `VoitureController` | `calcul()` retourne `double` brut sans gestion NPE | Retourne `ResponseEntity<?>` avec try/catch |
| 2 | `application.properties` | URL hardcodée `localhost` | Variables d'env Docker (`${DB_HOST:mysql}`) |
| 3 | `WebSecurityConfig` | Swagger bloqué par Security | URLs Swagger dans `permitAll()` |
| 4 | `application.properties` | `MySQL5Dialect` incompatible avec MySQL 8 | Changé en `MySQL8Dialect` |
| 5 | `init.sql` manquant | Rôles absents → `Role not found` au démarrage | Ajout de `init.sql` avec INSERT des rôles |

## 🛑 Arrêt

```bash
docker compose down          # Arrêter
docker compose down -v       # Arrêter + supprimer les données
```
