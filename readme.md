# Application Distopia

## requirements

Ce projet a été fait avec Spring Boot 4.2 avec Java 17 et Gradle. Les informations concernant la base de données sont dans un fichier `.env` qu'il faudra créer avec ces informations. La base de données est MariaDB 11.7.1. Dans le fichier `.env`, il doit y avoir la variable `motdepasse` contenant le mot de passe pour l'utilisateur de la base de données, la variable `user` contenant le nom d'utilisateur de la base de données et la variable `url` contenant l'URL de la base de données et son type (par exemple `jdbc:mariadb://localhost:3306/...`).

## comment utiliser l'application

Pour utiliser l'application, il faut lancer `TpSpringApplication`. Pour faire une bonne mise en service sans les données de test, on peut supprimer tout ce que contient la fonction `run` de cette classe et supprimer le constructeur ainsi que les variables de classe de `TpSpringApplication`.

## améliorations possibles

On peut améliorer avec les solutions suivantes :

      - ajouter tout le CRUD pour pouvoir permettre à ce que chaque entité puisse être modifiée, ajoutée ou supprimée sur l'interface web.

      - ajouter une entité User.

      - permettre à un utilisateur de réserver une séance de film à telle heure à tel endroit.

      - afficher la liste de tous les films directement.
      
      - ajouter des tests automatiques pour tester le programme.

      - permettre d'ajuster la taille des pages pour les films et les horaires de films.

## remarques

Il a été observé que la version de Spring Data lors d'une requête native avec la requête SQL de
findCinemaByNameOrOther de l'interface CinemaRepository sort des "ORDER BY JOIN." ce qu'on met. peu importe si c'est la bonne variable de classe Java ou le bon nom de colonne.

En dehors de cela, il n'y a rien d'autre à dire.


