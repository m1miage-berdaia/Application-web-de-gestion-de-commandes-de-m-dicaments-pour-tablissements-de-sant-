# 💊 GroMed - Healthcare Order Management System

Application web de gestion de commandes de médicaments pour les établissements de santé  
(hôpitaux, cliniques, pharmacies, EHPAD, etc.).

---

## 🚀 Présentation

**GroMed** est une plateforme permettant aux professionnels de santé de gérer efficacement leurs commandes de médicaments, en garantissant performance, fiabilité et gestion concurrente des données.

---

## 🏗️ Architecture

Le projet est basé sur une **architecture hexagonale (Ports & Adapters)** combinée à une architecture **3-tiers** :

### 🔷 Backend (Hexagonal Architecture)
- **Domain** : logique métier (entités, règles)
- **Application** : cas d’usage (services)
- **Infrastructure** : accès base de données (JPA / Oracle)
- **Adapters** : API REST (Spring WebFlux)

### 🔷 Architecture globale
- **Frontend** : React (UI)
- **Backend** : Spring Boot Reactive (WebFlux)
- **Database** : Oracle

---

## ⚙️ Fonctionnalités

### 👤 Utilisateurs
- Authentification sécurisée
- Gestion du profil
- Recherche avancée de médicaments (multi-critères)

### 🛒 Commandes
- Ajout au panier
- Validation de commande
- Commandes types (templates)
- Gestion des produits en stock / hors stock
- Livraison partielle automatique

### 📦 Gestion des stocks
- Stock physique vs logique
- Alertes de restock (< 100 unités)

### 📊 (Bonus)
- Statistiques sur commandes
- Analyse des données

---

## 🔐 Concepts techniques clés

- **Architecture hexagonale (Clean Architecture)**
- **Programmation réactive (Spring WebFlux)**
- **Transactions ACID**
- **Gestion de la concurrence**
- **Optimisation des performances (index, requêtes)**
- **Tests unitaires et intégration**

---

## 🛠️ Stack technique

### Backend
- Spring Boot Reactive (WebFlux)
- Kotlin / Java
- Spring Data / JPA
- Hibernate

### Frontend
- React.js
- HTML5 / CSS3 / JavaScript

### Base de données
- Oracle Database
- H2 (tests)

### Qualité & outils
- SonarQube (analyse de code)
- Git / GitHub
- IntelliJ IDEA / VS Code

---

## 📊 Qualité du code

Le projet utilise **SonarQube** pour :
- Analyse statique du code
- Détection des bugs et vulnérabilités
- Mesure de la couverture de tests
- Maintenabilité du code

---

## ▶️ Lancement du projet

### 🔹 Backend

```bash
cd backend
./mvnw spring-boot:run

### 🔹 Frontend
```bash
cd frontend
npm install
npm start