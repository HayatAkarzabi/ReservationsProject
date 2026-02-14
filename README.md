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

Le projet suit une architecture **en couches** :  


┌─────────────┐
│  Controller │ <-- gestion des requêtes HTTP
└──────┬──────┘
       │
┌──────▼──────┐
│   Service   │ <-- logique métier
└──────┬──────┘
       │
┌──────▼──────┐
│ Repository  │ <-- accès aux données via JPA
└──────┬──────┘
       │
┌──────▼──────┐
│   Entity    │ <-- classes mappées à la base de données
└─────────────┘
Chaque couche est indépendante, facilitant la maintenance et l’extension du projet.
User
 ├─ id
 ├─ name
 └─ email

Resource
 ├─ id
 ├─ name
 ├─ description
 └─ active (boolean)

Reservation
 ├─ id
 ├─ startTime
 ├─ endTime
 ├─ status (CREATED / CANCELLED)
 ├─ user (ManyToOne → User)
 └─ resource (ManyToOne → Resource)
 
 Relations clés :

Un User peut avoir plusieurs Reservations (OneToMany).

Une Resource peut être associée à plusieurs Reservations (OneToMany).

⚙️ Configuration et installation
Base de données PostgreSQL
sql:
CREATE DATABASE reservations;
Configurer les informations de connexion dans application.properties :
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

