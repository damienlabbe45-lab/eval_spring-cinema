# Application Distopia

## requirements

Ce projet a été fait avec Spring Boot 4.2 avec java 17 et gradle. Les informations concernant la base de données sont dans un fichier ".env" qu'il faudra créer avec ces informations. La base de donnée est maria-db 11.7.1. Dans le fichier .env, il doit avoir la variable "motdepasse" contenant le mot de passe pour l'utilisateur de la base de données, la variable user contenant le nom d'utilisateur de la base de données et la variable url contenant la base de données et son type. 

## comment utiliser l'application

Pour utiliser l'application, il faut run TpSpringApplication. Pour faire une bonne mise en service sans les données de test, on peut supprimmer tout ce que contient la fonction run de cette classe et supprimmer le contructeur ainsi que les variables de classes de TpSpringApplication.

## améliorations possibles

On peut améliorer avec les solutions suivantes :

      - ajouter tout le CRUD pour pouvoir permettre à ce que chaque entité puisse être modifié, ajouter ou supprimmer sur l'interface web.

      - ajouter une entité User.

      - permettre à un utilisateur de reserver une séance de film à tel heure à tel endroit.

      - afficher la liste de tout les films directement.
      
      - ajouter des tests automatiques pour tester le programme

      - permettre d'ajuster la taille des pages pour les films et les horaires de films.

## remarques

Il a été observé que la version de spring DATA lors d'une requète native avec la requète sql de
findCinemaByNameOrOther de l'interface CinemaRepository sort des "ORDER BY JOIN." ce qu'on met. peu importe si c'est si c'est la bonne variable de classe java ou le bon nom de colonne.

En dehors de cela, il n'y a rien d'autre à dire.


