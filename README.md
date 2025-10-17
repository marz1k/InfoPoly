# Infopoly : *la victoire se compile case après case*

![Plateau principal](./doc/demonstrations/Plateau.png)

Il est **conseillé** de lire ce document avant d'utiliser ce jeu !

## Membres de l'équipe
Réalisé par :
- **El-Khair Nourdine** : [el-khair.nourdine.etu@univ-lille.fr](mailto:el-khair.nourdine.etu@univ-lille.fr)  
- **Alex Marescaux** : [alex.marescaux.etu@univ-lille.fr](mailto:alex.marescaux.etu@univ-lille.fr)  
- **Baptiste Lavogiez** : [baptiste.lavogiez.etu@univ-lille.fr](mailto:baptiste.lavogiez.etu@univ-lille.fr)  
- **Ethan Robert** : [ethan.robert.etu@univ-lille.fr](mailto:ethan.robert.etu@univ-lille.fr)  
- **Mark Zavadskyi** : [mark.zavadskyi.etu@univ-lille.fr](mailto:mark.zavadskyi.etu@univ-lille.fr)  
- **Romain Harlaut** : [romain.harlaut.etu@univ-lille.fr](mailto:romain.harlaut.etu@univ-lille.fr)  

## Présentation 

**InfoPoly** est un jeu inspiré du Monopoly où les joueurs incarnent des étudiants de l’IUT qui doivent valider leurs **6 semestres pour obtenir leur BUT**.

Chaque semestre est réussi si le joueur atteint une note suffisante, calculée à partir de sa popularité (points d’influence). 

En cas d’échec de son année, il redouble avec une progression plus facile, mais une seconde erreur l’élimine. 

Le vainqueur est donc le dernier à rester à l'IUT ! 

Les propriétés du plateau représentent des salles et lieux de l’IUT, sur lesquels les joueurs peuvent construire des bureaux et des PC. Par exemple, la prison du Monopoly devient ici la salle de DS.

Ces lieux produisent des revenus (argent, influence), et entraînent également des loyers à payer pour d'impromptus visiteurs.. 
De plus, nous pouvons construire un **PC** sur une propriété en accumulant des *composants*, permettant de gagner de l'influence !

Des cartes spéciales, inspirées du lore des profs, apportent bonus et malus (argent, influence, prison…). 

Enfin, les joueurs peuvent utiliser leur influence pour conquérir les propriétés adverses et apporter du piment à la partie !

En somme, ce projet est l'occasion pour les BUT1 (qui ont pu tester notre projet, environ 30 personnes) de se familiariser avec les références récurrentes de l'IUT tout en s'amusant entre amis. Les animations (dé, carte chance, mouvement) maintiennent le joueur dans l'esprit du jeu en le captivant.
Nous avons pu voir plusieurs parties de testeurs durant entre 20 et 40 minutes, ce qui est un bon *feedback* quant à l'amusement qu'ils ont pu en tirer !

## Démonstrations

Mais une image vaut mieux que mille mots, **surtout dans la culture agile** :

### Création d'une partie
![Menu d'accueil](./doc/demonstrations/MenuAccueil.gif)

### Début d'une partie (achat propriété + carte chance)
![Début d'une partie](./doc/demonstrations/DebutPartie.gif)

Cet exemple montre la boucle principale d'un tour et ses animations.
L'affichage des dés est synchronisé avec leur valeur (si on a un 9, on nous affiche 5 et 4 par exemple) et c'est très satisfaisant à regarder.

### Achat de composants (équivalent maisons)
![Achat de composants](./doc/demonstrations/Composants.gif)

Lorsque l'on possède tous les composants sur une propriété, nous avons accès à un bonus d'influence, aidant donc à passer l'année !

### Affichage des propriétés des joueurs
![Propriétés](./doc/demonstrations/Proprietes.png)

Les informations des joueurs sont affichées ici (note, statut carcéral, statut d'élimination selon la note, liste des propriétés avec leur prix, couleur...)

### Reste à venir
Record samedi

## Instructions de lancement

Le projet a été converti en *.jar* (infopoly.jar), permettant un lancement et déploiement rapide, notamment pour la démo finale !
De ce fait, il convient d'utiliser le script **./run.sh** sur *Linux*. 
*Windows* gère différemment les terminaux, néanmoins l'environnement **Git Bash** (terminal Linux like sur windows) ou WSL permet d'interpréter le jeu de la même manière que Linux. 

Le jeu se lance donc dans un terminal, idéalement à part (pas dans l'IDE).
**Le terminal doit se mettre sur une police de taille 6 et en plein écran.** Le jeu est assez grand du fait que c'est un jeu de plateau et nous avons besoin d'afficher le nom des cases, d'où cette taille (voir démonstrations pour exemple) 

## Cheat codes

Des *cheat codes* permettent de tester l'application plus rapidement notamment lors des démos au client.

- "f" = fast mode, aucune animation (aucun sleep). Peut se déclencher au début du tour et se désactiver
- "input un nombre" = force le dé (le truque) pour qu'il produise le chiffre que l'on entre (utile pour aller à X position)
- "r" = force le redoublement du joueur. Peut se déclencher au début du tour (utile pour tester redoublement sans jouer)
- "e" = force l'élimination du joueur. Peut se déclencher au début du tour (utile pour tester animation victoire et algorithme)

## Informations de développement

Ce jeu a été réalisé en développement agile en 20h (Lundi 1 septembre, 13h30 à Mercredi 3 septembre, 17h30), de façon découpée en 10 sprints de 2h chacune. Nous étions tous *Product owner* et le Scrum Master tournait à chaque journée. À la fin de chaque sprint nous devions avoir une démo **fonctionnelle** et reliant nos nouvelles fonctionnalités. L'utilisation d'un *radiateur d'informations* (pris en photo à chaque sprint et traduit sur gitlab) nous permet d'avoir une gestion optimale de l'attribution des tâches et une communication améliorée. Il vaut mieux ne pas dire la classique phrase : "Qui bosse sur X feature là ?" au milieu du sprint.
Nous ne sommes pas vraiment des bêtes de course en Java, notre force a été l'organisation des tâches internes. La méthodologie, ou plutôt culture agile nous a permis de tirer profit de nos qualités de communication afin de tirer le maximum de chacun ! Chaque personne a su poser sa brique et un véritable foyer a été construit ; une bonne entente entre tous !


Concernant le code en lui-même, nous avons appliqué le principe de **responsabilité unique** au maximum, même si la qualité de code n'était pas vraiment maintenable avec des sprints de 2h !
Le code est également maintenu par des tests, ayant construit le projet avec Maven.
La library [Lanterna](https://github.com/mabe02/lanterna) nous permet d'avoir un meilleur contrôle sur le terminal grâce à des positions fixes (pas de reprint). Nous avons donc gagné beaucoup de temps grâce à cette library par rapport aux autres projets (un autre l'a utilisé).

Nous avons essayé de rendre chaque classe et chaque méthode *clair et lisible*, pour que même quelqu’un qui découvre le projet puisse s’y retrouver assez rapidement.

Enfin, voici l'UML de notre jeu pour un aperçu rapide :
![UML](./doc/UML/uml.png)