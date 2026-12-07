# TP6 : Microservices « Calculatrice » avec gRPC et Protocol Buffers
Architecture MicroServices, MPSRCC1, FSS, Fatma Cherif (suite du TP5)

## Description
`calcul-service` expose, en plus de son API REST, un serveur gRPC (ports 9091 et 9093) décrit par le contrat
`calcul.proto` (service `calcul.Calcul`, méthode `Calculer`). `historique-service` n'appelle plus `calcul-service`
par OpenFeign mais par un stub gRPC (`CalculGrpcClient`) : il trouve les instances dans Eureka, lit leur port gRPC
dans la métadonnée `grpc.port` et répartit les appels à tour de rôle. L'API REST, la passerelle et le serveur de
configuration ne changent pas. La limite `calcul.max-operande` du dépôt de configuration s'applique aussi aux appels gRPC.

## Modules
| Module | Port | Rôle |
|---|---|---|
| eureka-service | 8761 | Annuaire |
| config-service | 9999 | Serveur de configuration |
| calcul-service | 8081 (gRPC 9091) et 8083 (gRPC 9093) | Calculs en REST et en gRPC |
| historique-service | 8082 | Historique, client gRPC de calcul-service |
| gateway-service | 8888 | Passerelle |

## Lancement
1. Dézipper `calculatrice-config-repo.zip` (avec son `.git`) dans un chemin sans espace ni accent.
2. Adapter `spring.cloud.config.server.git.uri` dans `calculatrice-spring-cloud/config-service/src/main/resources/application.properties`.
3. Ouvrir `calculatrice-spring-cloud/pom.xml` dans IntelliJ (le code gRPC est généré par `protobuf-maven-plugin`).
4. Lancer dans l'ordre : eureka-service, config-service, calcul-service (8081), calcul-service
   (`--server.port=8083 --spring.grpc.server.port=9093`), historique-service, gateway-service.
5. Test direct du serveur gRPC : Postman, mode gRPC, `localhost:9091`, réflexion du serveur, méthode `Calculer`.

## Captures
**1. Code généré par `protoc` (`CalculGrpc.java`) et compilation Maven**
![code genere](captures/01-code-genere.png)

**2. Appel gRPC direct de calcul-service avec Postman (réflexion, réponse et statut gRPC)**
![postman](captures/02-postman-grpc.png)

**3. historique-service appelle calcul-service en gRPC : les appels alternent entre les deux instances**
![repartition](captures/03-repartition-grpc (2).png)

**4. Erreur gRPC : division par 0 (statut INVALID_ARGUMENT)**
![repartition](captures/05-postman-erreur.png)

**5. Eureka : chaque instance de calcul-service publie sa métadonnée `grpc.port` (9091 et 9093)**
![eureka](captures/04-eureka-metadonnees.png)

## Historique du dépôt de configuration
```
f119429 TP6 : port gRPC de calcul-service publie dans Eureka
c91517a Limite de calcul-service relevee a 2000
eab1803 Configuration initiale de la calculatrice
```
