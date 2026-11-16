# TP 12 : Composants Android & Tests UI avec Espresso

Bienvenue dans le dépôt du **TP 12** du module **Composant Android (M205)** (Filière : Développement Mobile).

Ce TP porte sur l'apprentissage et la mise en pratique des **tests d'interface utilisateur (UI Testing)** sous Android en utilisant la bibliothèque **Espresso**.

---

## 🎯 Résumé Simple et Clair du TP

### 1. Qu'est-ce qu'Espresso ?
Espresso est la bibliothèque officielle d'Android pour tester l'interface graphique (UI) de manière synchrone et robuste. Elle permet de :
- **Trouver des éléments** à l'écran (`onView(withId(...))`).
- **Effectuer des actions** sur ces éléments (`perform(click())`, `perform(typeText(...))`).
- **Vérifier des assertions** (`check(matches(...))`).

### 2. Les Concepts Clés du TP (QCM Corrigé)
- **`onView()`** : Permet d'identifier et de cibler un composant de l'interface utilisateur.
- **`perform()`** : Exécute une action sur la vue (clic, saisie de texte, effacement du clavier, etc.).
- **`check()`** : Vérifie l'état ou le contenu d'une vue.
- **`ActivityScenarioRule`** : Lance l'activité testée et gère son cycle de vie (création, destruction) automatiquement pendant les tests instrumentés.
- **`matches(isDisplayed())`** : Vérifie qu'un élément est bien visible à l'écran.
- **`matches(withText(...))`** : Vérifie le texte affiché dans un `TextView` ou `Button`.

---

## 🛠️ Implémentation Pratique dans ce Projet

Le projet contient un exemple concret d'application interactive avec son test Espresso associé :

1. **Interface Utilisateur ([activity_main.xml](app/src/main/res/layout/activity_main.xml))** :
   - Un `EditText` pour entrer un nom.
   - Un `Button` de validation.
   - Un `TextView` affichant un message de bienvenue personnalisé.

2. **Code Logique ([MainActivity.kt](app/src/main/java/com/example/tp_12___composant/MainActivity.kt))** :
   - Récupère la saisie de l'utilisateur lors du clic sur le bouton et met à jour le texte du `TextView`.

3. **Tests UI Espresso ([MainActivityEspressoTest.kt](app/src/androidTest/java/com/example/tp_12___composant/MainActivityEspressoTest.kt))** :
   - Test 1 : Vérifie que tous les composants initiaux sont affichés correctement.
   - Test 2 : Simule la saisie d'un nom ("Alice"), clique sur le bouton, et vérifie que le message `"Bonjour, Alice !"` s'affiche.
   - Test 3 : Teste le comportement lorsque le champ est vide.

---

## 🚀 Comment Lancer les Tests

1. Ouvrez le projet dans **Android Studio**.
2. Connectez un appareil Android physique ou lancez un Émulateur (AVD).
3. Exécutez les tests instrumentés via Gradle :
   ```bash
   ./gradlew connectedAndroidTest
   ```

---
*Réalisé dans le cadre du cursus de Développement Mobile (OFPPT).*
