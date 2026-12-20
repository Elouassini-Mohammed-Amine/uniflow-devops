## Stack Technique
- **Backend :** Java 21, Spring Boot 3
- **Base de données :** PostgreSQL (production) / H2 en mémoire (tests)
- **Tests :** JUnit 5, Mockito
- **Documentation API :** Swagger / OpenAPI
- **DevOps :** Docker, Docker Compose, Kubernetes, GitHub Actions (CI)

## Tests Unitaires
Les tests sont isolés de PostgreSQL grâce à une base H2 en mémoire configurée dans `uniflow/src/test/resources/application.properties`.

Pour exécuter la suite de tests :
```bash
cd uniflow
./mvnw test