# TP-20 - Architecture Microservices avec Spring Cloud

**Auteur:** Zineb  
**Date:** Janvier 2026  
**Cours:** Travaux Pratiques - Microservices

---

## Presentation du Projet
Projet de mise en oeuvre d'une architecture microservices utilisant Spring Cloud et Netflix Eureka pour la decouverte de services.

### Composants du systeme:
- **Serveur Eureka** : Registre central pour la decouverte de services
- **API Gateway** : Point d'entree unique pour toutes les requetes
- **Service Client** : Gestion des informations clients
- **Service Voiture** : Gestion du parc automobile avec liaison aux clients

## Architecture

```
                    ┌─────────────────┐
                    │  Eureka Server  │
                    │    (8761)       │
                    └────────┬────────┘
                             │
         ┌───────────────────┼───────────────────┐
         │                   │                   │
         ▼                   ▼                   ▼
┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐
│    Gateway      │ │ Client Service  │ │   Car Service   │
│    (8888)       │ │    (8081)       │ │    (8082)       │
└─────────────────┘ └─────────────────┘ └─────────────────┘
```

## Prérequis
- Java 17+
- Maven 3.6+
- MySQL 8.0+

## Configuration de la Base de Données
Assurez-vous que MySQL est en cours d'exécution sur le port 3306. Les bases de données seront créées automatiquement:
- `clientservicedb` pour le service client
- `carservicedb` pour le service voiture

## Démarrage des Services

### 1. Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
```
Accédez à http://localhost:8761 pour voir le tableau de bord Eureka.

### 2. Client Service
```bash
cd client-service
mvn spring-boot:run
```

### 3. Car Service
```bash
cd car-service
mvn spring-boot:run
```

### 4. Gateway
```bash
cd gateway
mvn spring-boot:run
```

## Endpoints

### Client Service
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /api/client | Liste tous les clients |
| GET | /api/client/{id} | Récupère un client par ID |
| POST | /api/client | Crée un nouveau client |

### Car Service
| Méthode | URL | Description |
|---------|-----|-------------|
| GET | /api/car | Liste toutes les voitures |
| GET | /api/car/{id} | Récupère une voiture par ID |
| POST | /api/car | Crée une nouvelle voiture |

### Accès via Gateway
- http://localhost:8888/SERVICE-CLIENT/api/client
- http://localhost:8888/SERVICE-CAR/api/car

## Structure du Projet

```
├── eureka-server/           # Service de découverte
├── gateway/                 # Passerelle API
├── client-service/          # Microservice Client
│   ├── entities/
│   ├── repositories/
│   ├── services/
│   └── controllers/
└── car-service/             # Microservice Voiture
    ├── entities/
    ├── models/
    ├── repositories/
    ├── services/
    └── controllers/
```

## Technologies Utilisées
- Spring Boot 3.2.0
- Spring Cloud 2023.0.0
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Data JPA
- MySQL
- Lombok

![alt text](image-1.png)

# CLIENT - Lister tous les clients (via Gateway)
![alt text](image-3.png)

# CLIENT - Voir un client par ID (via Gateway)
![alt text](image-4.png)

# CAR - Créer une voiture (direct ou via Gateway)
![alt text](image-5.png)

# CAR - Lister toutes les voitures + client enrichi (via Gateway)
![alt text](image-6.png)