# Microservices App - Emprunts (MSA)

Architecture microservices avec Eureka, Gateway, User, Book, Emprunter et Notification. Persistance MySQL par service et communication asynchrone via Kafka.

## Services
- eureka (eurika/): Service Discovery
- gateway (gateway/): API Gateway
- user (user/): gestion des utilisateurs (MySQL: db_user)
- book (book/): gestion des livres (MySQL: db_book)
- emprunter (emprunter/): gestion des emprunts (MySQL: db_emprunter) + producteur Kafka (topic: emprunt-created)
- notification (notification/): consommateur Kafka (topic: emprunt-created)

## Prérequis
- Docker et Docker Compose
- Maven (pour builder les JARs localement)

## Build
Construire chaque module séparément (depuis la racine, adaptez le chemin si besoin):

```bash
mvn -f eurika/pom.xml -DskipTests package
mvn -f gateway/pom.xml -DskipTests package
mvn -f user/pom.xml -DskipTests package
mvn -f book/pom.xml -DskipTests package
mvn -f emprunter/pom.xml -DskipTests package
mvn -f notification/pom.xml -DskipTests package
```

Chaque commande génère un JAR dans target/*.jar, utilisé par les Dockerfiles.

## Lancement

```bash
docker-compose up -d --build
```

Services exposés:
- Eureka: http://localhost:8761
- Gateway: http://localhost:9999
- MySQL:
  - db_user: localhost:3307
  - db_book: localhost:3308
  - db_emprunter: localhost:3309

## Tests rapides
- Créer un utilisateur via user-service, un livre via book-service (via leurs endpoints REST exposés à travers Gateway si configurés), puis créer un emprunt:

```
POST http://localhost:9999/emprunts/{userId}/{bookId}
```

L’événement `emprunt-created` sera publié par le service emprunter et consommé par `notification-service` (logs du conteneur).

## Kafka
- Zookeeper et Kafka sont déployés via Docker Compose.
- Topic utilisé: `emprunt-created`.

## BDD par service (Database per service)
Chaque service métier a sa base dédiée:
- user-service -> db_user
- book-service -> db_book
- emprunter-service -> db_emprunter

## Auteur
Travail réalisé par EL BOUNI Oualid
Lien Github: https://github.com/Oualid-Elb/microservicesapp
