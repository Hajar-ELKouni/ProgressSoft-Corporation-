# 📘 **README.md — SDET Assignment (ProgressSoft)**

# Deal Import Service – SDET Assignment

Ce projet développé avec **Spring Boot 3** implémente un service REST permettant d’importer des transactions financières (“Deals”) avec :

- ✔ Validation stricte
- ✔ Déduplication (pas de doublons)
- ✔ Gestion d’erreurs
- ✔ Import unitaire & batch
- ✔ Persistance PostgreSQL
- ✔ Tests Unitaires
- ✔ Tests d’Intégration (Testcontainers)
- ✔ Tests API (RestAssured)
- ✔ Tests Performance (K6)
- ✔ Couverture JaCoCo (objectif 100%)
- ✔ Docker Compose
- ✔ Makefile pour automatisation

Ce README explique comment exécuter l'application, les tests, la couverture et la performance.

---

# 📦 1. Technologies utilisées

| Technologie     | Rôle                |
| --------------- | ------------------- |
| Spring Boot 3   | Backend REST        |
| PostgreSQL      | Base de données     |
| JPA / Hibernate | Persistance         |
| JUnit 5         | Tests unitaires     |
| Mockito         | Mocking             |
| Testcontainers  | Tests d’intégration |
| RestAssured     | Tests API           |
| JaCoCo          | Couverture          |
| Docker Compose  | Infrastructure      |
| K6              | Performance testing |
| Makefile        | Automatisation      |

---

# 📁 2. Structure du projet

```
sdet-assignment/
 ├── performance/
 │    └── test_k6.js
 ├── src/
 │   ├── main/java/com/progresssoft/Bloomberg
 │   └── test/java/com/progresssoft/Bloomberg
 ├── docker-compose.yml
 ├── Makefile
 ├── pom.xml
 └── README.md
```

---

# 🚀 3. Lancer l'application

## 📌 Démarrer PostgreSQL avec Docker

```
docker-compose up -d
```

## 📌 Lancer Spring Boot

```
mvn spring-boot:run
```

L’API est disponible sur :
👉 **[http://localhost:8081](http://localhost:8081)**

---

# 🧪 4. Exécuter les tests

## ✔ 4.1 Tous les tests (unitaires + intégration + API)

```
mvn test
```

## ✔ 4.2 Tests + Couverture JaCoCo (build fail si <100%)

```
mvn clean verify
```

Voir le rapport :

```
target/site/jacoco/index.html
```

### 🎯 Objectif coverage : 100%

Couvre :

- validation
- parsing
- déduplication
- service d’import
- batch import

---

# 🧪 5. Tests unitaires

Portent sur :

- validation des champs
- formats ISO 8601
- montant positif
- ID deal obligatoire
- erreur doublon
- mapping DTO → Entity

---

# 🧪 6. Tests d’intégration (Testcontainers)

Les tests utilisent une **vraie base PostgreSQL** exécutée dans un conteneur.

Pour lancer uniquement les IT :

```
mvn test -Dtest=DealControllerIT
```

Couvre :

- repository réel
- API REST réelle
- comportement DB
- déduplication

---

# 🌐 7. Tests API – RestAssured

Les tests API valident :

- import unitaire
- import batch
- validation JSON
- erreurs
- duplications
- succès partiel batch

Lancer :

```
mvn test -Dtest=DealControllerIT
```

---

# ⚙ 8. Makefile

Permet d’exécuter toutes les commandes rapidement.

```
make up         → démarre PostgreSQL
make run        → lance l'application
make test       → exécute tous les tests
make coverage   → clean verify + JaCoCo
make perf       → lance le test K6
make clean      → nettoyage Maven
```

---

# 📊 9. Tests de performance (K6)

Script :
📄 `performance/test_k6.js`

## Exécuter :

```
k6 run performance/test_k6.js
```

Mesure :

- p95 < 1500 ms
- taux d’erreur < 1%
- stabilité sous charge
- déduplication correcte sous haute concurrence

---

# 📬 10. Postman Collection

Collection disponible dans :

```
postman/DealImport.postman_collection.json
```

Elle contient :

- import unitaire
- import batch
- erreurs validation
- doublon

Exécutable avec Postman Runner.

---

# 🐘 11. Configuration PostgreSQL

```
spring.datasource.url=jdbc:postgresql://localhost:5432/deals
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

---

# 🎯 12. Livrables ProgressSoft

| Livrable                | ✔   |
| ----------------------- | --- |
| API Spring Boot         | ✔   |
| Validation stricte      | ✔   |
| Déduplication           | ✔   |
| Tests Unitaires         | ✔   |
| Tests Intégration       | ✔   |
| Tests API RestAssured   | ✔   |
| Tests Performance K6    | ✔   |
| JaCoCo 100% coverage    | ✔   |
| Build fail si <100%     | ✔   |
| Docker Compose          | ✔   |
| Makefile                | ✔   |
| README.md professionnel | ✔   |

---

# ✨ 13. Auteur

**EL KOUNI HAJAR**
SDET / QA Automation Engineer
