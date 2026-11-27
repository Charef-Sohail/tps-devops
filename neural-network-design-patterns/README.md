# Neural Network Design Patterns

Ce projet construit un réseau de neurones configurable en Java et illustre
plusieurs Design Patterns : **Builder**, **Decorator**, **Strategy**,
**Adapter**, **Observer**, **State** et **Prototype**. Des aspects AspectJ
ajoutent également des contrôles de sécurité et la journalisation des
opérations.

## Architecture

Le réseau est composé de couches (`InputLayer`, `HiddenLayer` et
`OutputLayer`), elles-mêmes composées de neurones reliés par des connexions
pondérées. `NeuralNetworkBuilder` construit cette architecture et établit les
connexions entre couches successives.

![Diagramme de classes du réseau et des patterns](docs/class-diagram.png)

Les principales classes du cœur du réseau et du builder sont illustrées ici :

![Implémentation du réseau neuronal](docs/nt1.png)

![Opérations du réseau neuronal](docs/nt2.png)

![Propagation avant](docs/nt3.png)

![Configuration du builder](docs/ntb1.png)

![Ajout des couches avec décorateurs](docs/ntb2.png)

![Construction et connexions des couches](docs/ntb3.png)

## Patterns utilisés

### Builder

`NeuralNetworkBuilder` configure l'activation et le biais par défaut, ajoute
les couches et les observateurs, puis crée les connexions complètes entre
chaque couche et la suivante. L'API fluide rend l'architecture du réseau
explicite dans le code client.

### Decorator

`LayerDecorator` enveloppe une couche tout en conservant l'interface `Layer`.
Les décorateurs concrets ajoutent des traitements après le calcul des neurones :

- `NormalizationLayerDecorator` normalise les sorties de la couche par leur
  valeur absolue maximale ;
- `DropoutLayerDecorator` désactive aléatoirement des neurones selon le taux
  configuré.

![Implémentation du décorateur de couche](docs/la_decorator.png)

### Strategy et Adapter

`ActivationFunction` définit l'interface de calcul d'une activation.
`Sigmoid`, `Identity` et `SoftMax` proposent différentes stratégies
d'activation, choisies lors de la configuration du réseau.

`ActivationAdapter` adapte l'ancienne interface `OldActivationFunction` à
`ActivationFunction`, afin qu'elle puisse être utilisée par un neurone comme
les autres fonctions d'activation.

![Fonctions d'activation disponibles](docs/activation.png)

![Adaptateur de fonction d'activation](docs/ac_adapter.png)

### Observer

`NeuralNetwork` implémente `Observable`. Lors d'un changement d'état, il
notifie ses observateurs ; `Dashboard` affiche alors le nouvel état du réseau
et le nombre de couches.

### State

`NeuralNetwork` délègue `train()`, `fit()` et `predict()` à son état courant :

- `ConstructionState` permet de démarrer l'entraînement ou de passer à l'état
  prêt avec `fit()`, mais refuse les prédictions ;
- `TrainingState` empêche les prédictions et les opérations incompatibles
  pendant l'entraînement ;
- `TrainedState` exécute la propagation avant pour produire une prédiction.

### Prototype

`NeuralNetwork.clone()` crée un nouveau réseau, recopie ses couches, ses
neurones et leurs valeurs, puis recrée les connexions avec les mêmes poids.
L'application exécute une prédiction sur le clone après l'avoir préparé avec
`fit()`.

![Clonage des couches et des neurones](docs/clone1.png)

![Recréation des connexions du clone](docs/clone2.png)

## Aspects AOP

`SecurityAspect` intercepte `train()` et `fit()` et exige le rôle `ADMIN`.
`SecurityContext` permet de définir l'utilisateur et son rôle.

`LoggingAspect` journalise la durée des opérations importantes du réseau et
des traitements de couches dans `logs/neural-network.log`. La compilation
AspectJ est configurée dans le `pom.xml`.

![Configuration du compilateur AspectJ](docs/ajc.png)

![Sortie de journalisation AOP](docs/logs.png)

![Fichier de log du réseau](docs/logsD.png)

## Démonstration

`Application` construit un réseau avec trois neurones d'entrée, cinq neurones
cachés et deux neurones de sortie. La couche cachée utilise la normalisation
et un dropout de 20 % ; la couche de sortie utilise l'adaptateur d'activation.
Un `Dashboard` observe les changements d'état.

Le scénario vérifie ensuite :

1. qu'une prédiction est refusée avant l'entraînement ;
2. que l'entraînement sans rôle `ADMIN` est refusé ;
3. que l'authentification `admin` avec le rôle `ADMIN` permet l'entraînement
   et la prédiction ;
4. que le clone du réseau peut être préparé avec `fit()` puis utilisé pour
   prédire.

![Début de l'exécution](docs/execution1.png)

![Transitions d'état et traitement des couches](docs/execution2.png)

![Prédiction et clonage du réseau](docs/execution3.png)

![Exécution du clone](docs/execution4.png)

## Compilation et exécution

Le projet utilise Java 21, Maven et le compilateur AspectJ. Depuis le dossier
`neural-network-design-patterns` :

```bash
mvn compile
```

Le point d'entrée de la démonstration est `Application`.