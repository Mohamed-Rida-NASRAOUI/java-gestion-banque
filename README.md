# Gestion d'une banque en Java

Application Java de gestion de **comptes courants** et de **comptes épargne**, avec historique des opérations et extrait de compte. TP de programmation orientée objet réalisé à l'ECE Bordeaux (Bachelor Informatique).

## Fonctionnalités

- Création de comptes courants (avec découvert autorisé) et de comptes épargne (avec taux d'intérêt).
- Dépôts et retraits, avec frais sur les retraits et refus si le découvert est dépassé.
- Calcul et versement des intérêts sur les comptes épargne.
- Historique daté de chaque opération et **extrait de compte** formaté.
- Compteur global du nombre de comptes créés.

## Concepts de POO utilisés

- **Classe abstraite** `Compte`, spécialisée par `CompteCourant` et `CompteEpargne`.
- **Héritage et polymorphisme** : chaque type de compte applique ses propres règles de retrait.
- **Membres `static`** pour compter les comptes.
- **Énumération** `OperationType` (DEPOT, RETRAIT, INTERETS).

## Compiler et lancer

```bash
javac -d out $(find src -name "*.java")
java -cp out fr.ece.banque.app.Main
```

Le `Main` déroule un scénario de démonstration : création de trois comptes, opérations, retrait refusé, puis affichage des extraits.

## Structure

```
src/fr/ece/banque/
├── app/      Main.java              scénario de démonstration
├── model/    Compte, CompteCourant, CompteEpargne, Operation, OperationType
└── service/  Banque.java            gestion de l'ensemble des comptes
```

## Voir aussi

Mes autres projets sont présentés sur [mon portfolio](https://mohamed-rida-nasraoui.github.io/Portfolio/).
