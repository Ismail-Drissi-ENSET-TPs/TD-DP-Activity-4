## Exercice 1 – Correction

1. Une figure peut être soit un cercle, un rectangle ou un groupe de figures.

Explication :
On a une structure hiérarchique où :
- Cercle et Rectangle sont des objets simples
- Groupe de figures peut contenir d’autres figures (simples ou groupes)

C’est exactement le pattern Composite, qui permet de traiter de manière uniforme les objets simples et les compositions d’objets.

![Diagram 1](screenshots/q1.png)

2. Un plugin contient le squelette d’un algorithme dont deux parties sont variables.

L’application cliente peut instancier une implémentation concrète sans connaître sa classe.

Explication :
- Template Method : Le squelette de l’algorithme est défini dans une classe abstraite, et partie1 et partie2 sont laissées aux sous-classes.
- Factory Method : Permet à l’application cliente de créer une implémentation concrète du plugin sans connaître sa classe exacte.

Le Template Method seul ne gère pas la création des objets.

![Diagram 2](screenshots/q2.png)

3. Ajouter des responsabilités à un composant sans modifier son code source, avec traitement avant et après.

Explication :
Le pattern Decorator permet :
- d’envelopper un objet
- d’ajouter des comportements avant et après l’appel de traitement()
- sans modifier le composant original

![Diagram 3](screenshots/q3.png)

4. Informer Couloir, Caméra et Gardien quand le score du joueur change, avec un couplage faible.

Explication :
Le pattern Observer permet :
- à Joueur (Sujet) de notifier automatiquement
- les objets observateurs (Couloir, Caméra, Gardien)
- sans dépendre de leurs classes concrètes

![Diagram 4](screenshots/q4.png)


## Exercice 2 – Correction

![Diagramme UML du Framework](screenshots/partie2.png)

### Explication des choix de conception

1. **Pattern Strategy pour le filtrage** :
   - L'interface `FiltreStrategy` permet au framework de définir plusieurs stratégies de filtrage.
   - Les implémentations concrètes (`FiltreStandard`, `FiltreAvance`, `FiltreAdapter`) offrent flexibilité et extensibilité.
   - Le `FiltreAdapter` permet d'utiliser une logique de filtrage héritée (`ImplNonStandard`) sans modifier son code.

2. **Pattern Template Method pour la compression** :
   - La classe abstraite `Compresseur` définit le squelette de l'algorithme de compression.
   - Les sous-classes (`CompresseurZIP`, `CompresseurJPEG`) implémentent des étapes spécifiques de l'algorithme, assurant l'extensibilité.

3. **Configuration dynamique du comportement** :
   - La classe `ImageProcessor` permet une configuration dynamique des stratégies de filtrage et de compression à l'exécution.
   - Cela garantit que le framework est ouvert à l'extension et fermé à la modification.

4. **Interaction avec l'utilisateur** :
   - La classe `Application` montre comment le framework peut être utilisé de manière interactive, permettant aux utilisateurs de sélectionner dynamiquement les stratégies de filtrage et de compression.

Ces choix de conception garantissent que le framework respecte les principes de modularité, de flexibilité et de maintenabilité.