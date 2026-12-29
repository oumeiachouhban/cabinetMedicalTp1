# TP1 – Application Monolithique : Gestion d'un Cabinet Médical

## Réalisé par
**CHOUHBAN Oumenia** – Master IPS – Faculté des Sciences de Rabat

---

## Description
Application Spring Boot monolithique organisée en couches (`model`, `repository`, `service`, `web`) permettant de gérer les patients, médecins, rendez-vous et consultations d'un cabinet médical, avec une base de données H2 en mémoire.

Ce TP correspond à la phase 1 du projet évolutif **Gestion d'un Cabinet Médical**, en préparation de la découpe en microservices (TP2).

---

## Architecture du projet
- `model` : entités JPA (`Patient`, `Medecin`, `RendezVous`, `Consultation`)
- `repository` : interfaces Spring Data JPA
- `service` : logique métier et validations
- `web` : contrôleurs REST et gestion des erreurs (`GlobalExceptionHandler`)
- `config` : initialisation des données (`DataInitializer`)

---

## Technologies utilisées
- Java 17 / 21
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Base de données H2 (en mémoire)
- Lombok
- Maven

---

## Lancement
Lancer la classe `CabinetMedicalTp1Application` depuis IntelliJ, ou en ligne de commande :

```bash
mvn spring-boot:run
```

L'application démarre sur : `http://localhost:8080`

---

## Fonctionnalités implémentées

### Gestion des patients
- Créer un patient
- Lister les patients
- Récupérer un patient par id
- Supprimer un patient

### Gestion des médecins
- Créer un médecin
- Lister les médecins
- Récupérer un médecin par id
- Supprimer un médecin

### Gestion des rendez-vous
- Créer un rendez-vous entre un patient et un médecin
- Lister tous les rendez-vous
- Lister les rendez-vous d'un patient
- Lister les rendez-vous d'un médecin
- Récupérer / supprimer un rendez-vous

### Gestion des consultations
- Enregistrer une consultation à partir d'un rendez-vous
- Lister les consultations

---

## Règles métier et validations

- Un rendez-vous vérifie que :
  - le créneau (date) n'est pas déjà pris → `"Le RDV est pris par un patient"`
  - le médecin existe → `"Le medecin n'existe pas"`
  - le patient existe → `"Le patient n'existe pas"`
- Une consultation exige :
  - une date de consultation
  - un rapport non vide
  - un rendez-vous existant
- Gestion centralisée des erreurs via `GlobalExceptionHandler` :
  - `400 Bad Request` pour les règles métier non respectées
  - `404 Not Found` pour les endpoints inexistants

---

## Endpoints REST

| Méthode | URL | Description |
|---|---|---|
| GET | `/patients` | Lister les patients |
| POST | `/patients` | Créer un patient |
| GET | `/patients/{idPatient}` | Récupérer un patient |
| DELETE | `/patients/{idPatient}` | Supprimer un patient |
| GET | `/medecins` | Lister les médecins |
| POST | `/medecins` | Créer un médecin |
| GET | `/medecins/{id}` | Récupérer un médecin |
| DELETE | `/medecins/{id}` | Supprimer un médecin |
| GET | `/rendezvous` | Lister les rendez-vous |
| GET | `/rendezvous/patient/{idPatient}` | RDV d'un patient |
| GET | `/rendezvous/medecin/{idMedecin}` | RDV d'un médecin |
| POST | `/rendezvous` | Créer un rendez-vous |
| GET | `/rendezvous/{id}` | Récupérer un rendez-vous |
| DELETE | `/rendezvous/{id}` | Supprimer un rendez-vous |
| GET | `/consultations` | Lister les consultations |
| POST | `/consultations` | Enregistrer une consultation |

---

## Base de données H2

Console web : `http://localhost:8080/h2-console`

- JDBC URL : `jdbc:h2:mem:cabinetMedicalTp1DB`
- Utilisateur : `sa`
- Mot de passe : *(vide)*

---

## Exemples de tests

### Lister les patients
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/patients" -Method Get
```

### Créer un médecin
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/medecins" -Method Post -ContentType "application/json" -Body '{"nom":"Dr. Karim Idrissi","specialite":"Cardiologie","email":"karim@cabinet.ma"}'
```

### Créer un rendez-vous
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/rendezvous" -Method Post -ContentType "application/json" -Body '{"dateRdv":"2026-05-10","statut":"PLANIFIE","patient":{"id":1},"medecin":{"id":1}}'
```

### Créer une consultation
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/consultations" -Method Post -ContentType "application/json" -Body '{"dateConsultation":"2026-05-10","rapport":"Patient en bonne sante","rendezVous":{"id":1}}'
```

### Cas invalide : patient inexistant
```powershell
curl.exe -i -X POST http://localhost:8080/rendezvous -H "Content-Type: application/json" -d "{\"dateRdv\":\"2026-05-13\",\"statut\":\"PLANIFIE\",\"patient\":{\"id\":999},\"medecin\":{\"id\":1}}"
```
Résultat attendu : `400 Bad Request` avec `{"erreur":"Le patient n'existe pas"}`

---

## Lien GitHub du projet

https://github.com/oumeniachouhban/cabinetMedicalTp1