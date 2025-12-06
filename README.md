Pipeline Kafka — Exemple complet de microservices (Spring Boot)

Ce projet propose un ensemble de microservices Java (Spring Boot) illustrant un pipeline d’événements avec Apache Kafka. Il montre un flux complet : génération d’événements, distribution via Kafka, traitement en temps réel avec Kafka Streams et visualisation via un dashboard web.

Le projet inclut des services indépendants, des scripts PowerShell pour l’orchestration et une configuration Docker Compose pour Kafka et Zookeeper.

Sommaire

Vue d’ensemble

Architecture & flux de données

Modules & responsabilités

Ports & environnement

Stack technique

Démarrage local

Commandes Kafka utiles

Endpoints REST

Topics utilisés

Tests & validation

Observabilité & bonnes pratiques

Dépannage

Vue d’ensemble

Le système comprend cinq services principaux :

Producer HTTP : reçoit et envoie des messages via REST.

Supplier : génère périodiquement des événements.

Consumer : consomme les messages et expose les données via une API.

Analytics : Kafka Streams pour transformations et agrégations (ex. comptage de mots).

Web Dashboard : visualisation en temps réel via WebSocket et polling.

Flux logique :

Producer / Supplier -> Kafka topics -> Consumer & Analytics -> Output topics -> Dashboard


Les producteurs envoient vers les topics messages et page-views.

Le consumer traite et expose les données.

L’analytics-service effectue des calculs et publie les résultats sur des topics de sortie (analytics-output, word-count-output).

Le dashboard récupère les données via API/WebSocket.

Modules & responsabilités
Module	Description
producer-service	Endpoints REST pour poster messages et page views
supplier-service	Génération automatique d’événements (intervalle configurable)
consumer-service	Consommation et traitement des messages, exposition API
analytics-service	Kafka Streams pour analyses et agrégations
web-dashboard	UI Thymeleaf + WebSocket pour visualiser les métriques

Les application.yml de chaque service configurent Kafka, les topics et les paramètres runtime.

Ports par défaut
Service	Port
Producer	8081
Consumer	8082
Supplier	8083
Analytics	8084
Dashboard	8085
Kafka	9092
Zookeeper	2181
Stack technique

Java 17+ / Spring Boot

Apache Kafka & Kafka Streams

Spring Cloud Stream

UI : Thymeleaf + WebSocket (SockJS/STOMP)

Build : Maven

Conteneurisation : Docker & Docker Compose

Démarrage local (Windows PowerShell)

Prérequis : Docker Desktop, JDK 17, Maven

# Démarrer Kafka/Zookeeper
.\start-kafka.ps1

# Construire tous les services
.\build-all.ps1

# Lancer les services
.\run-all.ps1

# Dashboard accessible sur
http://localhost:8085


Pour démarrer un service individuellement : mvn spring-boot:run depuis son dossier.

Commandes Kafka utiles (depuis le container)
# Créer un topic
docker exec -it kafka-broker kafka-topics --create --topic test-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

# Consommer depuis la console
docker exec -it kafka-broker kafka-console-consumer --topic messages --bootstrap-server localhost:9092 --from-beginning

# Produire depuis la console
docker exec -it kafka-broker kafka-console-producer --topic messages --bootstrap-server localhost:9092

Endpoints REST (exemples)

Producer :
POST http://localhost:8081/api/messages — envoyer un message JSON
POST http://localhost:8081/api/pageviews — envoyer une page view

Consumer :
GET http://localhost:8082/api/messages — récupérer les messages consommés

Analytics :
GET http://localhost:8084/api/analytics/wordcount — obtenir le comptage de mots

Dashboard :
GET http://localhost:8085 — interface web

Exemple curl pour poster un message :

curl -X POST http://localhost:8081/api/messages -H "Content-Type: application/json" -d '{"content":"test message","sender":"unit"}'

Topics utilisés

messages — flux principal des messages

page-views — événements de navigation

analytics-output — résultats analytiques

page-analytics-output — analyses spécifiques aux pages

word-count-output — sorties du comptage de mots

Tests & validation

test-kafka.ps1 : vérifications manuelles via la console Kafka

Tests automatisés : via Embedded Kafka ou Docker Compose

Observabilité & bonnes pratiques

Spring Actuator pour métriques & endpoints de santé

Export métriques vers Prometheus + Grafana

Dead-letter topics et stratégies de retry

Séparer clairement producteur / consommateur / analytics

Documenter les topics et externaliser les configurations

Ajouter tests d’intégration couvrant toute la chaîne

Dépannage rapide

Vérifier Docker et containers Kafka/Zookeeper : docker ps

Contrôler les ports : Get-NetTCPConnection -LocalPort 8081,8082,8083,8084,8085

Consulter logs d’une application Spring Boot : mvn spring-boot:run

Conclusion

Ce projet est une base pour explorer des architectures événementielles avec Kafka et Spring Boot : production/consommation d’événements, traitement en flux, interface temps réel, montée en charge et résilience.