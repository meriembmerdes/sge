# SGE - Système de Gestion des Étudiants

## Description
Application Spring Boot permettant la gestion des :

- Étudiants
- Filières
- Modules
- Notes

Le projet utilise :
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- PostgreSQL

---

## Technologies utilisées

- Java 17
- Spring Boot
- Spring Security
- JWT
- Hibernate / JPA
- PostgreSQL
- Maven

---

## Configuration

### Base de données PostgreSQL

Créer une base de données :

```sql
CREATE DATABASE sge_db;
```

Modifier le fichier `application.properties` :

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sge_db
spring.datasource.username=postgres
spring.datasource.password=123456
```

---

Le serveur démarre sur :

```txt
http://localhost:8082
```

---

## Authentification

### Register

POST `/auth/register`


### Login

POST `/auth/login`

Retourne un token JWT à utiliser dans les requêtes protégées.

---

## Endpoints principaux

### Filières

- GET `/filieres`
- POST `/filieres`

### Modules

- GET `/modules`
- POST `/modules`

### Étudiants

- GET `/etudiants`
- POST `/etudiants`

### Notes

- GET `/notes`
- POST `/notes`

---

## Exemple de création d'une note

```json
{
  "valeur": 15,
  "etudiant": {
    "id": 1
  },
  "module": {
    "id": 1
  }
}
```

---

## Problème rencontré

Un problème de configuration Spring Security provoque une erreur :

```txt
403 Forbidden
```

lors de la création des notes (`POST /notes`).

Le problème est lié aux règles d'autorisation dans `SecurityConfig`.

Les autres fonctionnalités du projet fonctionnent correctement :
- Authentification JWT
- Gestion des étudiants
- Gestion des filières
- Gestion des modules

---

## Auteur

Meriem
