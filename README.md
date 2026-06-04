
# Tours de Hanoï — INF1004

Implémentation en console du puzzle des Tours de Hanoï en Java, avec mode interactif et résolution automatique récursive.

## Fonctionnalités

- Jeu interactif — déplacer manuellement les anneaux entre les tours A, B et C
- Résolution automatique récursive avec affichage de chaque étape
- Nombre d'anneaux configurable (1 à 9)
- Réinitialisation du jeu à tout moment
- Validation des déplacements illégaux

## Concepts démontrés

- Récursivité
- Structure de pile (Stack) implémentée manuellement
- Interface générique Java (`Pile`)

## Technologies

- Java (console)

## Lancer le projet

```bash
# Compiler
javac *.java

# Exécuter
java Main
```

## Structure

```
Main.java        — point d'entrée et menu interactif
ToursHanoi.java  — logique du jeu et résolution récursive
Tour.java        — structure de pile représentant une tour
Anneau.java      — modèle d'un anneau
Pile.java        — interface générique de pile
```

---

Projet universitaire solo — cours INF1004, UQTR.
