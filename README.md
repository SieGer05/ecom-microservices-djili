# Micro-Services Application - E-commerce App 

> **Auteur : DJILI Mohamed Amine**

## Objectif

L'objectif de ce TP était de créer une application basée sur une architecture micro-services permettant de gérer les factures contenant des produits et appartenant à des clients, tout en intégrant des services de configuration centralisée et de découverte de services.

## Description du projet

### 1. Création des micro-services

* **Customer-Service** : Service permettant de gérer les clients. Il utilise une base de données H2 en mémoire pour stocker les informations des clients. Les paramètres de configuration sont centralisés dans le Config Server et injectés via `@ConfigurationProperties`.
* **Inventory-Service** : Service pour gérer les produits. Les informations sur les produits sont accessibles via des endpoints REST.
* **Billing-Service** : Service de facturation qui communique avec `Customer-Service` et `Inventory-Service` via OpenFeign pour générer des factures associant clients et produits.

### 2. Gateway et routage

* **Spring Cloud Gateway** : Mise en place d'une passerelle pour centraliser le routage vers les différents micro-services.
* **Routage statique et dynamique** : Le routage initial est statique, mais la configuration dynamique via le Config Server a été intégrée pour permettre la mise à jour des routes sans redémarrage.

### 3. Service de découverte

* **Eureka Discovery Service** : Tous les micro-services sont enregistrés sur le serveur Eureka pour permettre le service discovery et la communication inter-services.
* Les micro-services utilisent `eureka.client.service-url.defaultZone` pour se connecter au serveur Eureka.

### 4. Configuration centralisée

* **Config-Service** : Service de configuration centralisée qui récupère les fichiers `.properties` depuis un repository GitHub public.
* Exemple : `customer-service.properties`, contenant les paramètres de la base de données, Eureka, Config Server, REST et management.
* Les micro-services importent les configurations via `spring.config.import=optional:configserver:`.
* Gestion de profils `dev` et `prod` via des fichiers `customer-service-dev.properties` et `customer-service-prod.properties`.

### 5. Gestion des paramètres et injection

* Les paramètres globaux  et spécifiques aux clients  sont injectés dans les services et testés via des endpoints REST.
* `@EnableConfigurationProperties(CustomerConfigParams.class)` a été utilisé pour que Spring Boot puisse lier automatiquement les propriétés au record `CustomerConfigParams`.

### 6. Base de données et console H2

* Base H2 en mémoire configurée dans `customer-service.properties`.
* Console H2 activée pour visualiser les données.
* Initialisation des clients via `CommandLineRunner`.

## Résultat

* Tous les micro-services sont fonctionnels et interconnectés via Eureka.
* La configuration centralisée fonctionne correctement : les modifications dans le repository GitHub sont reflétées dans les micro-services.
* Les endpoints REST pour tester la configuration permettent de vérifier l'injection des propriétés.

## Repository GitHub

Le repository contenant tous les fichiers de configuration et le code des micro-services : [https://github.com/SieGer05/ecom-config-repo](https://github.com/SieGer05/ecom-config-repo)

## Conclusion

Ce TP a permis de mettre en pratique la création d'une architecture micro-services complète avec Spring Boot, incluant :

* La gestion de clients, produits et factures.
* L'utilisation d'Eureka pour le service discovery.
* L'intégration de Spring Cloud Gateway pour le routage.
* La centralisation de la configuration via Config Server et GitHub.
* La gestion de profils et de propriétés injectées dynamiquement.

Cette configuration centralisée rend l'application plus flexible, maintenable et facilement extensible pour de futurs micro-services.
