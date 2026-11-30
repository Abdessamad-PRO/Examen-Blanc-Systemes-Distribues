# Système de Gestion de Commandes - Architecture Microservices

## 📋 Vue d'ensemble du projet

Ce projet implémente un système de gestion de commandes basé sur une architecture microservices avec les patterns CQRS (Command Query Responsibility Segregation) et Event Sourcing. Le système utilise Spring Boot, Spring Cloud, Axon Framework et PostgreSQL.

![Architecture Globale](img/1.png)

## 🏗️ Architecture du Système

### Services Principaux

![Services Architecture](img/2.png)

Le système est composé des microservices suivants :

1. **Discovery Service** - Service de découverte (Eureka Server)
2. **Config Service** - Centralisation de la configuration
3. **Gateway Service** - API Gateway
4. **Customer Service** - Gestion des clients (CQRS/Event Sourcing)
5. **Inventory Service** - Gestion de l'inventaire (CQRS/Event Sourcing)

### Infrastructure

![Infrastructure](img/3.png)

- **Axon Server** - Plateforme Event Sourcing pour la gestion des événements
- **PostgreSQL** - Base de données relationnelle
- **PgAdmin** - Interface d'administration PostgreSQL

## 📁 Structure du Projet

```
Examen-Blanc-SDIA/
├── config-service/          # Service de configuration centralisée
├── discovery-service/       # Service Eureka pour la découverte
├── gateway-service/         # API Gateway
├── customer-service/        # Microservice Client
├── inventory-service/       # Microservice Inventaire
├── docker-compose.yaml      # Configuration Docker
├── pom.xml                  # POM parent Maven
└── img/                     # Images de documentation
```

## 🔧 Technologies Utilisées

### Backend
- **Java 21** - Langage de programmation
- **Spring Boot 4.2.0** - Framework d'application
- **Spring Cloud 2026.0.0** - Framework microservices
- **Axon Framework 4.13.0** - CQRS et Event Sourcing
- **Spring Data JPA** - Persistance des données
- **PostgreSQL** - Base de données
- **Lombok** - Réduction du code boilerplate

### Infrastructure
- **Docker** - Conteneurisation
- **Docker Compose** - Orchestration des conteneurs
- **Axon Server** - Serveur Event Sourcing
- **Eureka** - Service Discovery
- **Spring Cloud Config** - Configuration centralisée

### Documentation
- **SpringDoc OpenAPI 3.2.1** - Documentation API automatique

## 🚀 Démarrage Rapide

### Prérequis
- Docker et Docker Compose installés
- Java 21
- Maven 3.x

### Lancer l'infrastructure

```bash
docker-compose up -d
```

Cette commande démarre :
- Axon Server (ports 8024, 8124)
- PostgreSQL (port 5432)
- PgAdmin (port 8088)

### Accéder aux services

- **Axon Dashboard**: http://localhost:8024
- **PgAdmin**: http://localhost:8088
  - Email: med@gmail.com
  - Password: azer
- **Eureka Dashboard**: http://localhost:8761
- **Config Server**: http://localhost:8888

## 📚 Détail des Services

### 1. Discovery Service (Eureka Server)

**Port**: 8761

Service de découverte permettant aux microservices de s'enregistrer et de se découvrir mutuellement.

**Configuration**:
```properties
spring.application.name=discovery-service
server.port=8761
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```

![Discovery Service](img/4.png)

### 2. Config Service

**Port**: 8888

Centralise la configuration de tous les microservices. Utilise le profil `native` pour charger les configurations depuis le classpath.

**Configuration**:
```properties
spring.application.name=config-service
server.port=8888
spring.profiles.active=native
spring.cloud.config.server.native.search-locations=classpath:/config
```

### 3. Gateway Service

API Gateway qui route les requêtes vers les différents microservices et gère l'authentification et la sécurité.

### 4. Customer Service

Microservice de gestion des clients implémentant l'architecture CQRS/Event Sourcing.

**Architecture CQRS**:
- **Command Side**: Gestion des commandes (Create, Update, Delete)
- **Query Side**: Lecture optimisée des données
- **Event Sourcing**: Stockage des événements pour reconstituer l'état

**Structure**:
```
customer-service/
├── commands/
│   ├── aggregates/    # Agrégats Axon
│   ├── commands/      # Commandes
│   └── controllers/   # Contrôleurs REST
├── queries/
│   ├── entities/      # Entités JPA
│   ├── handlers/      # Event Handlers
│   └── controllers/   # Contrôleurs de lecture
```

### 5. Inventory Service

**Port**: 8083 (par défaut)

Microservice de gestion de l'inventaire avec architecture CQRS/Event Sourcing.

**Fonctionnalités**:
- Gestion des catégories de produits
- Gestion des produits (création, mise à jour du stock)
- Réservation de produits pour les commandes
- Suivi des statuts de produits (AVAILABLE, OUT_OF_STOCK, IN_PRODUCTION, ABANDONED)

#### Structure du Service

```
inventory-service/
├── command/
│   ├── enums/
│   │   └── ProductStatus.java
│   ├── commands/
│   │   ├── CreateCategoryCommand.java
│   │   ├── CreateProductCommand.java
│   │   ├── UpdateProductStockCommand.java
│   │   └── ReserveProductCommand.java
│   ├── events/
│   │   ├── CategoryCreatedEvent.java
│   │   ├── ProductCreatedEvent.java
│   │   ├── ProductStockUpdatedEvent.java
│   │   └── ProductReservedEvent.java
│   ├── aggregate/
│   │   ├── Category.java
│   │   └── Product.java
│   └── controller/
│       └── InventoryCommandController.java
└── query/
    ├── entity/
    │   ├── CategoryView.java
    │   └── ProductView.java
    ├── repository/
    │   ├── CategoryViewRepository.java
    │   └── ProductViewRepository.java
    ├── handler/
    │   └── InventoryEventHandler.java
    └── controller/
        └── InventoryQueryController.java
```

#### API Endpoints

**Command Side**:
- `POST /api/categories` - Créer une catégorie
- `POST /api/products` - Créer un produit
- `PUT /api/products/{productId}/stock` - Mettre à jour le stock

**Query Side**:
- `GET /api/categories` - Lister toutes les catégories
- `GET /api/categories/{id}` - Obtenir une catégorie
- `GET /api/products` - Lister tous les produits
- `GET /api/products/{id}` - Obtenir un produit

![Inventory Service](img/5.png)

## 🔌 Configuration Docker

### docker-compose.yaml

```yaml
services:
  axon-server:
    image: axoniq/axonserver:latest
    ports:
      - "8024:8024"  # HTTP Dashboard
      - "8124:8124"  # gRPC
  
  postgres:
    image: postgres:16
    environment:
      - POSTGRES_DB=Exams-blanc-accounts_db
      - POSTGRES_USER=admin
      - POSTGRES_PASSWORD=1234
    ports:
      - "5432:5432"
  
  pgadmin4:
    image: dpage/pgadmin4:latest
    ports:
      - "8088:80"
    environment:
      PGADMIN_DEFAULT_EMAIL: med@gmail.com
      PGADMIN_DEFAULT_PASSWORD: azer
```

## 🎯 Patterns Implémentés

### CQRS (Command Query Responsibility Segregation

Séparation des opérations de lecture et d'écriture :
- **Command Side**: Gère les écritures via Axon Framework
- **Query Side**: Gère les lectures via JPA repositories

### Event Sourcing

Stockage de l'état sous forme d'événements :
- Chaque changement d'état génère un événement
- L'état actuel est reconstitué à partir des événements
- Permet l'audit trail et la reconstitution historique

### Microservices

Architecture distribuée avec :
- Service Discovery (Eureka)
- API Gateway
- Configuration Centralisée
- Communication asynchrone via événements

## 📊 Base de Données

### PostgreSQL Configuration

- **Database**: Exams-blanc-accounts_db
- **User**: admin
- **Password**: 1234
- **Port**: 5432

### Tables

**Customer Service**:
- customers (table de lecture)

**Inventory Service**:
- categories (table de lecture)
- products (table de lecture)

## 🔍 Monitoring

### Axon Dashboard

Accessible sur http://localhost:8024, permet de :
- Visualiser les événements
- Monitorer les commandes
- Voir l'état des agrégats

### Eureka Dashboard

Accessible sur http://localhost:8761, permet de :
- Voir les services enregistrés
- Monitorer l'état des instances

## 🛠️ Développement

### Compiler le projet

```bash
mvn clean install
```

### Lancer un service spécifique

```bash
cd inventory-service
mvn spring-boot:run
```

### Tests

Chaque service inclut des tests unitaires et d'intégration.

## 📝 Notes de Configuration

### Axon Framework Configuration

Les services utilisent Axon Framework pour :
- La gestion des commandes
- Le stockage des événements
- La projection des données côté query

### Spring Cloud Config

Le config-service centralise les configurations. Chaque microservice peut récupérer sa configuration au démarrage.

## 🤝 Contribution

Ce projet est développé dans le cadre d'un examen blanc sur les architectures microservices et les patterns CQRS/Event Sourcing.

## 📄 Licence

Projet académique - Examen Blanc SDIA

---

**Date**: Novembre 2026  
**Version**: 1.0.0  
**Auteur**: Équipe de développement
