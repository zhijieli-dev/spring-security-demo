# Spring Security Demo

Progetto didattico per mettere in pratica l'autenticazione con JWT e l'autorizzazione basata sui ruoli in un'API REST per la gestione delle attività personali.

## Funzionalità

- Registrazione degli utenti con controllo dell'unicità di username ed email.
- Hash delle password con BCrypt.
- Login con generazione di un token JWT valido per un'ora.
- Autenticazione stateless con verifica del token JWT tramite Spring Security.
- Consultazione del profilo dell'utente autenticato.
- Creazione, visualizzazione, modifica ed eliminazione delle proprie attività.
- Gestione dello stato delle attività (`PENDING` e `COMPLETED`).
- Accesso basato sui ruoli `USER` e `ADMIN`, con consultazione di tutti gli utenti e di tutte le attività riservata agli amministratori.

## Tecnologie utilizzate

- Java 17
- Spring Boot e Spring MVC
- Spring Security e OAuth2 Resource Server
- JSON Web Token (JWT)
- Spring Data JPA e Hibernate
- MySQL
- Maven
- Lombok
