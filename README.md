# 📌 Reservation Management API

API REST développée avec **Spring Boot**, permettant la gestion complète des utilisateurs, des ressources et des réservations.  
Conçue pour être **modulaire, extensible et testable**, avec une architecture claire et des bonnes pratiques.

---

## 🚀 Technologies utilisées

- **Java 21**  
- **Spring Boot 4**  
- **Spring Data JPA / Hibernate**  
- **PostgreSQL**  
- **Maven**  

---

## 📂 Architecture du projet

Le projet suit une architecture en couches :

- controller → gestion des requêtes HTTP
- service → logique métier
- repository → accès aux données (JPA)
- entity → classes mappées à la base de données


## 🗄️ Modèle de données

### User
- id
- name
- email

### Resource
- id
- name
- description
- active

### Reservation
- id
- startTime
- endTime
- status (CREATED, CANCELLED)
- user (relation ManyToOne)
- resource (relation ManyToOne)

---

## ⚙️ Configuration

### Base de données PostgreSQL

Créer une base :
CREATE DATABASE reservations;


## ⚙️ Configurer les informations de connexion dans application.properties :
spring.datasource.url=jdbc:postgresql://localhost:5432/reservations
spring.datasource.username=<votre_user>
spring.datasource.password=<votre_mot_de_passe>
spring.jpa.hibernate.ddl-auto=update

Lancer le projet
mvn spring-boot:run
Accéder à l’API via http://localhost:8080/
Tester avec Postman ou Swagger si disponible.

📊 Règles métier

-Une réservation ne peut pas chevaucher une autre réservation sur la même ressource.

-Les réservations doivent avoir un utilisateur et une ressource valides.

-Les ressources inactives ne peuvent pas être réservées.

-Champs obligatoires pour une réservation : startTime, endTime, status.

🚧 Limites connues

-Pas de gestion avancée des rôles utilisateurs.

-Pas de notifications ou alertes en temps réel.

-Interface utilisateur minimale (tests via Postman).

-Gestion des fuseaux horaires non implémentée.

