# Support de cours du projet HEPIAL
Dans ce dossier, vous trouverez tous les supports de cours du projet HEPIAL.

## Parties du projet
0. Analyse léxicale
    - L'analyseur léxical (fichier flex) vous est fourni. Vous n'avez pas à le modifier, cependant vous pouvez le consulter afin d'améliorer votre compréhension du TP.
1. Grammaire, de la table des symboles et de l'arbre abstrait
    - [Présentation / Documentation](0-Grammaire_TableDesSymboles_ArbreAbstrait.pdf)
    - L'analyse syntaxique (basé sur la grammaire décrite dans le document ci-dessus) vous est fourni dans le fichier [hepial.cup](../Project/hepial.cup). Vous n'avez pas à modifier la grammaire présente dans le fichier.
    - Des TODO et HINT sont disponibles dans les fichiers suivant afin de vous aider à réaliser cette partie:
        - [/Project/hepial.cup](../Project/hepial.cup)
        - [/Project/Visitors/SourceCodeGenerator.java](../Project/Visitors/SourceCodeGenerator.java)
    - Les dossiers suivants peuvent être utilisés pour y stocker les class que vous développez et contiennent déjà quelque exemple pour vous aider à débuter l'arbre abstrait :
        - [/Project/TDS](../Project/TDS/): Contient les classes utilisées pour construire la table des symboles. 
        - [/Project/ArbreAbstrait](../Project/ArbreAbstrait/): Contient les classes utilisées pour construire l'arbre abstrait.
        - [/Project/Utils](../Project/Utils/): Dossier pouvant vous permettre de stocker toutes classes utiles à votre projet.
2. Analyse sémantique
    - L'analyse sémantique de ce projet (dans un vrai langage c'est plus conséquent) consiste à vérifier les éléments suivants: 
        1. Lors de l'utilisation d'une variable (ou de son affectation), vérifiez son existence (HINT: la TDS peut être utile...)
        2. Vérification de la concordance des types (on affecte pas un boolean à un int, on additionne pas un boolean avec un int, on attend un boolean dans le test d'un if et pas autre chose, etc.)
        3. Vérifiez qu'il n'y a pas de modification de la valeur des constantes
    - L'implémentation se réalise dans le fichier [/Project/Visitors/SemanticAnalyzer.java](../Project/Visitors/SemanticAnalyzer.java)
3. Production du code cible
    - Le ByteCode est à générer dans le format JASMIN (outils convertissant un fichier avec des instructions de la JVM en binaire)
    - [Documentation](3-ProductionCodeCible.pdf)
        - **ATTENTION**: Ce fichier contient la description de déclaration de fonctions et de tableaux que vous pouvez ignorer (utilisé dans une version plus complète du TP donné precedent).
    - L'implémentation se réalise dans le fichier [/Project/Visitors/ByteCodeGenerator.java](../Project/Visitors/ByteCodeGenerator.java)

## Autres documentations

Deux design pattern sont principalement utilisé dans ce projet:
- [Singleton](https://fr.wikipedia.org/wiki/Singleton_(patron_de_conception))
- [Visitor](DesignPattern/visitor.pdf)

Vous pouvez trouver des documentations complémentaires dans le dossier [Autres documentations](Autres%20documentations/).
**ATTENTION:** Ces documentations peuvent autant vous aider que vous desservir si vous ne les lisez pas avec un esprit critique quant à l'utilité des éléments qui vous y sont présentés.
En effet, ces deux documents (tirés de livres ou de cours) sont beaucoup plus complet que nécessaire dans ce TP. Par exemple, la table des symboles est décrite de façon à pouvoir y stocker la fonction dans laquelle est déclarée la variable / constante.
HEPIAL ne présentant pas de fonctions dans la version qui vous est demandé d'implémenter cette complexité n'est pas nécessaire.
En cas de doute, demandez aux enseignants du cours. Ne recopiez / implémentez pas "bêtement" ce que vous y lisez.