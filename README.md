# SmartFactory Monitor

Surveillance intelligente d'une usine en architecture microservices
(module Applications Web Distribuees, ESPRIT).

**Equipe :** Roua Boulila, Kenza Hannafi, Farah Amor, Houyem Bensaid, Hazem Hadded, Moujib Chaabani

## Structure du depot
```
Backend/
  eureka-server/      annuaire des services (port 8761)
  api-gateway/        point d'entree unique (port 8080)
  <service>/          un dossier par microservice (a ajouter)
Frontend/             application Angular
Documentation/
  Presentation/
  Diagrams/
  CONVENTIONS.md      noms, ports, chemins, topics Kafka  <-- a lire
```

## Demarrage (ordre important)
Prerequis : JDK 21, Maven.

1. Eureka : `cd Backend/eureka-server && mvn spring-boot:run` -> http://localhost:8761
2. Gateway : `cd Backend/api-gateway && mvn spring-boot:run` -> http://localhost:8080
3. Puis les microservices.

## Ajouter son microservice
1. Creer une branche : `git checkout develop && git checkout -b feature/<service>`
2. Creer le projet dans `Backend/<service>/` (Java 21, Spring Boot 3.5.6).
3. Dependances : `spring-cloud-starter-netflix-eureka-client` + Spring Cloud BOM 2025.0.0.
4. Dans `application.properties` : nom et port du tableau de `Documentation/CONVENTIONS.md`, plus
   ```
   eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
   ```
5. Verifier que le service apparait dans http://localhost:8761 puis qu'il repond via la Gateway :
   `http://localhost:8080/api/...`
6. Ouvrir une Pull Request vers `develop`.

## Git
Branches : `main`, `develop`, `feature/<service>`.
