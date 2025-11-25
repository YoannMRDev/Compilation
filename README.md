# Projet HEPIAL du cours Technique de compilation

## Marche à suivre pour commencer le projet (Dojo)

1. À faire par les deux membres du groupe:
   1. Installez la CLI du projet Dojo: https://dojo.isc-hesge.ch/user-doc/cli/installation/
   2. Connectez-vous à Dojo à partir de votre compte githepia/gitedu: https://dojo.isc-hesge.ch/user-doc/cli/authentification/
2. À faire par un seul membre du groupe:
   1. Renseignez-vous sur le nom d'utilisateur Gitlab de votre binôme. Ce n'est pas forcément `prenom.nom` complet. Par exemple: Michaël Jean Minelli devient `michael.minelli` ou encore Stéphane Malandain devient `stephane.malandai` (oui sans le n final).
   2. Créez l'exercice basé sur l'énoncé du TP avec la commande (remplacez `stephane.malandai`par le nom d'utilisateur récupéré ci-dessus) :
   ```bash
   dojo exercise create --members_username stephane.malandai --assignment "Technique de compilation - TP"
   ```
3. À faire par les deux membres du groupe:
   1. Clonez le git du projet en local et commencez à travailler :)


## IDE

Afin de réaliser le projet, nous vous recommandons d'utiliser l'IDE **IntelliJ IDEA**. Vous pouvez le télécharger gratuitement à l'adresse suivante: https://www.jetbrains.com/idea/download/

En tant qu'étudiant vous avez le droit à la version Ultimate gratuitement en vous inscrivant ici: https://www.jetbrains.com/shop/eform/students/

Le projet a été créé de sorte à tirer parti des fonctions de cet IDE (plugins, configuration de lancement, etc.).
Bien entendu l'utilisation d'IntelliJ IDEA n'est ni obligatoire, ni nécessaire, mais recommandée.


### Plugins

IntelliJ Idea possède un système de plugins accessible via le menu *File > Settings > Plugins*.

Pour faciliter le développement, nous vous recommandons d'installer les plugins suivants:
- `.ignore`: Prise de charge par l'IDE des fichiers .ignore de plusieurs type dont le .gitignore
- `Makefile Language`: Ajoute la coloration syntaxique et l'autocompletion aux fichiers Makefile
- `Cup Support`: Ajoute la coloration syntaxique aux fichiers .cup


## Projet
### Fichiers / Dossiers interdits de modification
Afin d'assurer la bonne marche du TP avec le système de test automatique, il est interdit (et inutile) de modifier les fichiers et dossiers suivants:
- Fichiers
    - `Project/hepial.flex`
    - `Project/Makefile`
    - `Project/run.sh`
    - `docker-compose.yml`
    - `Dockerfile`
    - `dojo-assigment.json`
    - `.gitlab-ci.yml`
    - `README.md`
- Dossiers
    - `Project/bin`
    - `Project/lib`
    - `Project/Tests`
    - `Images`

Toute modification de ces fichiers / dossiers sera annulée au moment du push sur le git.


### TODO et Astuces
En parcourant le code, vous trouverez des TODO ainsi que des HINT vous rappellent ce que vous avez à faire et où.


### Tests
#### Type de fichiers de sortie des tests
Dans le dossier *Tests* nous vous fournissons 11 code source HEPIAL (les *.input) qui couvre l'ensemble des possibilités du langage. Avec ces codes sources, vous sont également fournis les sorties attendues pour :
- *SourceCodeGenerator* (*.source) qui réécrit le code à partir de l'arbre abstrait. **ATTENTION:** Votre résultat peut être légèrement différent du nôtre. Du moment que toutes les instructions sont présentes et dans le bon ordre, c'est tout bon.
- *ByteCodeGenerator* (*.bytecode) qui génère le bytecode Jasmin. **ATTENTION:** Votre bytecode peut contenir des différences avec le nôtre en fonction de certains choix que vous ferez à l'implémentation.
- *Output* (*.output) qui est le retour console de l'exécution du programme. **ATTENTION:** Contrairement au deux points précédent, l'exécution des codes d'exemple doit produire strictement la même sortie qu'attendue dans le fichier output.

#### Dojo (Tests automatiques)
L'utilisation de l'outil Dojo permet d'avoir des tests automatisés lors du push sur le repository git via l'utilisation de la Pipeline Gitlab.

Cela est déclenché automatiquement et vous pouvez voir les résultats sur Gitlab dans le menu *Build > Pipelines*:

1. Cliquez sur le "Status" de la dernière pipeline en date (tout en haut)
![Exemple d'exécution de la commande](Images/Pipeline_1.png)
2. Puis, cliquez sur le bouton nommé Dojo  
![Exemple d'exécution de la commande](Images/Pipeline_2.png)
3. Vous voyez alors les résultats de l'exécution de votre code. À droite, vous trouvez également un bouton pour accéder aux "Artifacts" qui sont les fichiers de logs de l'exécution de votre code qui vous permettront de mieux comprendre ce qui s'est passé.
![Exemple d'exécution de la commande](Images/Pipeline_3.png)


#### Tests locaux

##### Tests complet Dojo locaux (avec analyse sémantique)
Afin de tester en local ce qui sera effectué sur Dojo, suivez les étapes suivantes: 
- Installez Docker sur votre machine: https://docs.docker.com/get-docker/
- Lancez la commande suivante depuis la racine du git:
```bash
dojo exercise run
```
- Dans le dossier spécifié par la sortie de la commande précédente ("Execution results folder"), vous trouverez tous les détails de l'exécution de votre code. Notamment les fichiers *.source, *.bytecode et *.output (voir explications ci-dessus). Vous pouvez comparer ces fichiers avec ceux fournis dans le dossier *Tests*.

![Exemple d'exécution de la commande](Images/dojoResults.png)

##### Tests via makefile (permet l'utilisation de tests personalisés)
Pour afficher le code source généré à partir de l'arbre abstrait
> make source

Pour afficher le bytecode
> make bytecode

Pour compiler et exécuter du code HEPIAL
> make run

Le paramètre **CODE** permet de choisir le code HEPIAL à donner en entrée (par défaut: Tests/test_base_with_sementic_issue.input). Exemple:
> make run CODE=Tests/test_1.input

*La commande "make" correspond à la commande "make source"*


## Rendu

### Documentation
Votre documentation (à mettre dans le dossier "Documentation") devra contenir tout ce qui est nécessaire pour :

- Introduction / Conclusion / etc.
- Expliquer vos choix.
- Expliquer (voir représenter) les classes permettant de construire l'arbre abstrait.
- Expliquer votre analyse sémantique.
- De manière générale, tout ce qu'il vous semble nécessaire à la bonne compréhension de votre implémentation du projet.
- Nous indiquer ce qui marche et ce qui ne marche pas.
- Répartition du travail au sein du groupe.
- Problèmes éventuels.
- Source de possible bout de code provenant d'internet (**Attention à ne pas en abuser**).

Le format d'édition du rapport vous est laissé libre. Cependant, afin de s'assurer que nous puissions lire correctement
votre document, seuls les rendus finaux au format PDF ou Markdown (ce dernier format ne signifie pas que nous attendons une
documentation "lite") seront acceptés.


### Présentation
La présentation dure 15mn tout compris. C'est-à-dire 10mn de présentation et 5mn de questions. 
Il s'agit de nous présenter votre travail, vos choix, la répartition du travail, vos difficultés, etc.
Une démo de votre projet est également attendue (comprise dans les 10mn). Merci de préparer la démo à l'avance afin de ne pas perdre de temps lors de la présentation.


