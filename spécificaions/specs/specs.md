# Spécifications fonctionnelles — Application Distopia

## 1. Objectif et périmètre
**Distopia** est une application web de gestion d'un réseau de cinémas en France. Elle permet de gérer les adresses et les cinémas, de rechercher et consulter des cinémas avec pagination, d'afficher les films programmés dans un cinéma donné et de consulter les séances à venir pour un film donné, tout en s'appuyant sur un modèle de données incluant les salles (`MovieTheater`), les sièges (`Seat`) et les séances (`MovieSchedule`).

Les écrans de gestion complète du CRUD pour l'ensemble des entités, la gestion des comptes utilisateurs et la réservation de places sur une séance font partie des améliorations envisagées.

## 2. Modèle métier et règles de gestion

* **Adresse (`Adress`)**
  * Identifiée par `addressId` (`IDENTITY`) et caractérisée par `city` (obligatoire), `street` (obligatoire) et `postalCode` (obligatoire).
  * `postalCode` doit contenir exactement 5 chiffres (`\d{5}`).
  * `street` doit contenir au moins un chiffre et une minuscule, et suivre le format numéro + espace + texte avec au moins une lettre minuscule.
  * Unicité : contrainte `uniqueadress` sur `(city, street, postalCode)`.
  * Relation & suppression : associée à plusieurs cinémas (`OneToMany` sur `cinemas`) ; ne peut pas être supprimée si elle est référencée par un cinéma.

* **Cinéma (`Cinema`)**
  * Identifié par `cinemaID` (`IDENTITY`) et caractérisé par `cinemaName` (obligatoire, 1 à 50 caractères) et `adress` (obligatoire, `ManyToOne` avec `CascadeType.ALL` et jointure unique).
  * Unicité : contrainte `uniquecinema` sur `(cinema_name, adress_address_id)`.
  * Relation & suppression : associé à plusieurs salles (`OneToMany` sur `movieTheaters`) ; ne peut pas être supprimé s'il existe des éléments liés en base.

* **Salle de cinéma (`MovieTheater`)**
  * Identifiée par `movieTheaterId` (`IDENTITY`) et caractérisée par `movieTheaterName` (obligatoire) et `numberOfSeats` (entier).
  * Contraintes : unicité `uniquemovietheater` sur `(cinema_cinemaid, movie_theater_name)` et contrainte de vérification `numberseatspositif` (`number_of_seats > 1`, avec validation `@Min(2)`).
  * Relations : rattachée à un `Cinema` (`ManyToOne` avec `CascadeType.ALL`), associée à des sièges (`ManyToMany` avec `Seat`) et à des séances (`OneToMany` vers `MovieSchedule` avec `CascadeType.ALL` et `orphanRemoval = true`).

* **Siège (`Seat`)**
  * Identifié par `id` (`IDENTITY`) et caractérisé par `rows` (`seat_row`, obligatoire) et `columns` (`seat_column`, obligatoire).
  * Unicité : contrainte `uniqueseat` sur `(seat_row, seat_column)`.
  * Relation : relié à plusieurs salles via une relation `ManyToMany` (`movieTheater`).

* **Film (`Movie`)**
  * Identifié par `movieId` (`IDENTITY`) et caractérisé par `title` (obligatoire) et `movieLength` (durée en minutes, obligatoire).
  * Unicité : contrainte `uniquemovie` sur `(title, movie_length)`.
  * Relations & affichage : lié à ses séances (`OneToMany` vers `MovieSchedule` avec `CascadeType.ALL` et `orphanRemoval = true`) ; affiché par cinéma via ses séances dans les salles du cinéma, sans doublon.

* **Séance (`MovieSchedule` & `MovieScheduleId`)**
  * Clé primaire composée (`@IdClass(MovieScheduleId.class)`) reposant sur `movie` (`movie_id`), `movieTheater` (`movie_theater_id`) et `schedule` (`LocalDateTime`, obligatoire).
  * Consultation : filtrage sur les séances futures (`schedule > current_timestamp`) lors de la recherche par titre de film.

* **Pagination (`PaginatorController` / `PaginatorApp`)**
  * Taille par défaut de 5 éléments, ajustable entre **2 et 11** éléments inclus.

## 3. Parcours et cas d'usage

* **Cinémas (`/cinema`, `/index`, `/update_size`)** : affichage paginé et recherche par mot-clé (`keyword` nettoyé) sur le nom du cinéma, le nom de salle ou le titre de film, avec ajustement de la taille de page (`2..11`) conservant le mot-clé.
* **Création, modification et suppression de cinéma (`/add_cinema`, `/edit_cinema`, `/delete_cinema`)** : gestion du nom et de l'adresse associée (`addressId`), validation des champs, gestion des erreurs d'intégrité (`DataIntegrityViolationException`) et retours par messages flash.
* **Gestion des adresses (`/adress`, `/add_adress`, `/edit_adress`, `/delete_adress`)** : consultation de la liste, création et modification avec validation des règles et détection des doublons, suppression protégée si l'adresse est utilisée par un cinéma.
* **Films par cinéma (`/movie`)** : recherche par nom de cinéma (`name`) retournant la liste paginée et dédoublonnée des films (titre et durée en minutes).
* **Séances à venir par film (`/movie_schedule`)** : recherche par titre de film (`movie`) retournant la liste paginée des séances futures avec titre, durée, horaire, nom de salle, nom de cinéma et adresse complète.