# Projet Serveur-Clients de Calcul

## Description
Ce projet implémente un serveur central capable de gérer plusieurs clients simultanément pour effectuer des opérations arithmétiques simples (addition, soustraction, multiplication et division). Chaque client peut se connecter au serveur, envoyer deux nombres et une opération, puis recevoir le résultat calculé.

Le projet comprend :
- **Server_Calcule** : le serveur principal.
- **Clien1, Clien2, Clien3** : trois clients indépendants pouvant se connecter au serveur.

---

## Fonctionnalités
- Serveur multiclients utilisant `ServerSocket` et **Threads**.
- Chaque client est géré par un thread séparé pour permettre la communication simultanée.
- Les opérations disponibles :  
  1. Addition (`+`)  
  2. Soustraction (`-`)  
  3. Multiplication (`*`)  
  4. Division (`/`) (avec gestion de la division par zéro)
- Possibilité d'arrêter le serveur en entrant `1` dans la console.

---

## Particularité sur la gestion des threads
- **Nous n'utilisons pas l'héritage de la classe `Thread`.**
- **Nous utilisons l'interface `Runnable`** pour créer des threads pour chaque client :
  1. On crée une classe `ClientHandler` qui **implémente `Runnable`**.
  2. On passe la connexion `Socket` au constructeur.
  3. On crée un nouveau thread en faisant `new Thread(handler).start();`.
- Cette méthode est considérée comme **plus flexible et modulaire** que l'héritage direct de `Thread`.

---

## Pré-requis
- Java JDK 8 ou supérieur.
- IDE comme NetBeans, IntelliJ ou Eclipse (facultatif, peut être exécuté depuis la console).

---

## Instructions d'utilisation

### Lancer le serveur
1. Ouvrir le fichier `Server_Calcule.java`.
2. Compiler et exécuter.
3. Le serveur écoute sur le port **5000**.
4. Pour arrêter le serveur, entrer `1` dans la console.

### Lancer un client
1. Ouvrir le fichier `ClienX.java` (X = 1, 2 ou 3).
2. Compiler et exécuter.
3. Entrer les informations demandées :
   - Premier nombre
   - Type d'opération (1=addition, 2=soustraction, 3=multiplication, 4=division)
   - Deuxième nombre
4. Le résultat s'affichera dans la console.

---

## Exemple de fonctionnement

**Serveur :**


Le serveur est en attente...
Nouveau Client connecte
Bonjour Client 1 dans G8S1 ISIL Server
Resultat envoyé au client: 15


**Client :**

le client connecte...
entre le premier nombre : 10
Entrez 1 pour addition, 2 pour la soustraction, 3 pour la multiplication, 4 pour la division
1
entre le deuxieme nombre 5
Envoyer : 10 + 5
result reçu 15


---

## Notes
- Chaque client doit avoir un identifiant unique.
- La division par zéro est gérée et renvoie une erreur côté serveur.
- Le projet est principalement destiné à des fins pédagogiques.

---

## Auteur
**Khaldi Yasser**  
Groupe 8, Section 1, ISIL
