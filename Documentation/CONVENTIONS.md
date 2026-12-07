# Conventions communes — SmartFactory Monitor

A respecter par toute l'equipe pour que les services se branchent entre eux.

## Versions
Java 17, Spring Boot 3.5.6, Spring Cloud 2025.0.0.

## Noms des services (spring.application.name)
Ce nom sert dans Eureka, dans la Gateway (`lb://nom`) et dans OpenFeign.
Toujours en minuscules avec des tirets.

| Service | spring.application.name | Port | Responsable | Base |
|---|---|---|---|---|
| Eureka Server | eureka-server | 8761 | Socle | - |
| API Gateway | api-gateway | 8090 | Socle | - |
| Utilisateurs | user-service | 8081 | Farah | H2 |
| Machines | machine-service | 8082 | Kenza | H2 |
| Evenements | event-service | 8083 | Houyem | MySQL |
| Alertes | alert-service | 8084 | Hazem | H2 |
| Maintenance | maintenance-service | 8085 | Moujib | MySQL |
| Pieces de rechange | spare-parts-service | 8086 | Roua | MySQL |
| Analytique | analytics-service | 8087 | Equipe | MongoDB |
| Keycloak | - | 8180 | Socle | - |
| Kafka | - | 9092 | Socle | - |

## Chemins exposes par la Gateway
| Chemin | Service |
|---|---|
| /api/users/** | user-service |
| /api/machines/**, /api/categories/** | machine-service |
| /api/events/** | event-service |
| /api/alerts/**, /api/alert-rules/** | alert-service |
| /api/interventions/** | maintenance-service |
| /api/spare-parts/** | spare-parts-service |
| /api/analytics/** | analytics-service |

Chaque controleur utilise exactement ces chemins (sans prefixe de service en plus).

## Topics Kafka (noms uniques)
| Topic | Publie par | Consomme par |
|---|---|---|
| measure.received | event-service | alert-service |
| alert.created | alert-service | maintenance-service, analytics-service |
| stock.low | spare-parts-service | analytics-service |
| intervention.done | maintenance-service | machine-service, analytics-service |

## API REST
- Pluriel, minuscules, pas de verbe dans l'URI.
- Codes : 200, 201 (+ Location), 204, 400, 404, 409.
- Erreurs au format Problem Details (RFC 9457), jamais de stack trace.
- Contrat OpenAPI/Swagger ecrit avant le code.

## Git
- Branches : `main` (stable), `develop` (integration), `feature/<service>`.
- On ne pousse jamais directement sur `main`.
- Commits courts et clairs.
