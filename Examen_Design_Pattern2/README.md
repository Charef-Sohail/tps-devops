# Examen Design Patterns 2

Ce projet met en scène un système de gestion d'agents et de transactions. Il
combine des patterns de création, structurels et comportementaux, ainsi que
des aspects AspectJ pour la sécurité, la journalisation et la mise en cache.

![Diagramme de classes et patterns du projet](docs/class-diagram.png)

## Modèle métier et Builder

`Transaction` est un objet construit avec `Transaction.builder()`. Son
`TransactionBuilder` permet de renseigner l'identifiant, la date, le montant
et le type (`VENTE` ou `ACHAT`). La date est fixée par défaut à la date du
jour ; la construction valide l'identifiant et le type, et refuse les
montants négatifs.

![Test du Builder et validation des transactions](docs/testTransaction.png)

## Observer et Strategy

`Agent` joue à la fois le rôle d'observateur et d'observable. Lorsqu'une
transaction lui est ajoutée, il notifie ses abonnés avec un `Event`.
Chaque agent observateur délègue le traitement de la notification à sa
stratégie `NotificationStrategy` :

- `DefaultStrategy` affiche la notification ;
- `ScoringStrategy` met à jour un solde en ajoutant les ventes et en
  soustrayant les achats ;
- `HistoryStrategy` conserve l'historique des transactions reçues.

![Test des notifications et stratégies d'agents](docs/testAgent.png)

## Singleton, Adapter et Decorator d'affichage

`AgentContainer` est un Singleton à initialisation paresseuse et double
vérification, qui centralise les agents et l'afficheur. Il délègue
l'affichage à l'interface `HDMI`.

`HdmiVgaAdapter` adapte un projecteur `VGA` afin qu'il puisse être utilisé
comme un afficheur `HDMI`. `TimestampHdmiDecorator` ajoute un horodatage au
contenu transmis avant de le déléguer à l'afficheur enveloppé. Les deux
peuvent être combinés.

![Test du conteneur Singleton et de l'adaptateur HDMI/VGA](docs/testContainer.png)

## Prototype

`Agent.clone()` crée un nouvel agent suffixé par `_Clone` et copie les
transactions présentes. Le clone possède sa propre liste de transactions ;
les stratégies sont réutilisées. Le scénario de test ajoute ensuite une
transaction au clone et affiche l'original et sa copie.

![Test du Prototype, de l'Adapter et du Decorator](docs/testExtraPatterns.png)

## Aspects AOP

Trois annotations marquent les méthodes concernées :

- `@Log` demande à `LoggingAspect` de mesurer et afficher la durée d'exécution ;
- `@Cachable` active `CachingAspect` pour mémoriser le résultat de
  `Agent.getMaxTransaction()`. L'ajout d'une transaction invalide ce cache ;
- `@SecuredBy(roles = ...)` confie à `SecurityAspect` la vérification des rôles
  de l'utilisateur courant dans `SecurityContext`.

`AgentContainer.addAgent()` et `removeAgent()` exigent le rôle `ADMIN`, tandis
que `displayState()` est accessible aux rôles `ADMIN` ou `USER`.

![Tests de journalisation, cache et invalidation](docs/testLogAndCache.png)

## Scénario principal

La classe `com.enset.Application` regroupe les démonstrations :

1. trois agents échangent des notifications, avec les stratégies scoring et
   historique ;
2. les appels répétés à `getMaxTransaction()` illustrent cache miss, cache
   hit et invalidation après ajout d'une transaction ;
3. les tentatives non authentifiée puis avec le rôle `USER` montrent le refus
   d'accès à une opération réservée à `ADMIN` ;
4. l'authentification admin permet d'utiliser le conteneur, de cloner un agent
   et d'afficher son état sur écran HDMI puis sur projecteur VGA avec
   horodatage.

![Première partie du scénario principal](docs/testApp1.png)

![Contrôle d'accès et authentification admin](docs/testApp2.png)

![Affichage HDMI et VGA dans le scénario principal](docs/testApp3.png)

![Fin du scénario principal](docs/testApp4.png)

## Exécution des tests

Le projet utilise Maven et AspectJ. Depuis le dossier
`Examen_Design_Pattern2`, compiler les aspects et les classes :

```bash
mvn compile
```

Le point d'entrée de la démonstration complète est `com.enset.Application`.
Des démonstrations ciblées sont disponibles dans `com.enset.tests` :
`TestTransaction`, `TestAgent`, `TestContainer`, `TestExtraPatterns` et
`TestLogAndCache`.