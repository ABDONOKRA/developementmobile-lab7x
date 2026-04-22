# 🌟 Galerie de Stars - Android Application

Une application Android élégante permettant d'explorer une collection de célébrités avec des fonctionnalités de recherche, de filtrage et de partage.

## 📱 Aperçu de l'Application

L'application **Galerie de Stars** offre une expérience utilisateur fluide pour découvrir des personnalités célèbres. Elle utilise des animations modernes et une interface épurée basée sur Material Design.

### ✨ Fonctionnalités Clés

*   **Écran de démarrage (Splash Screen) :** Une introduction animée avec rotation et mise à l'échelle du logo pour une transition fluide.
*   **Liste de Célébrités :** Affichage performant via `RecyclerView` avec des images circulaires (`CircleImageView`).
*   **Recherche en temps réel :** Filtrez instantanément la liste des stars par nom grâce à la barre de recherche intégrée.
*   **Partage social :** Partagez l'application ou vos stars préférées avec vos amis via l'API `ShareCompat`.
*   **Gestion des images :** Chargement asynchrone et mise en cache des images avec la bibliothèque **Glide**.

## 🎥 Démo Vidéo

Voici une démonstration des fonctionnalités de l'application :

> **Note :** Insérez ici le lien vers votre vidéo de démonstration.
> 
> [![Regarder la vidéo](https://img.shields.io/badge/YouTube-Regarder%20la%20d%C3%A9mo-red?style=for-the-badge&logo=youtube)](URL_DE_VOTRE_VIDEO_ICI)

---

## 🛠️ Stack Technique

*   **Langage :** Java
*   **SDK Android :** Compile SDK 36, Target SDK 35, Min SDK 24
*   **Bibliothèques tierces :**
    *   `Glide` : Pour le chargement fluide des images.
    *   `CircleImageView` : Pour les avatars arrondis.
    *   `AppCompat` & `Material Components` : Pour l'interface utilisateur.
    *   `ConstraintLayout` : Pour des layouts flexibles.

## 📂 Structure du Projet

*   `ui` : Contient les activités (`SplashActivity`, `ListActivity`).
*   `adapter` : Gère l'affichage des données dans le `RecyclerView`.
*   `service` : Fournit les données (simulées ou API).
*   `beans` : Modèles de données (`Celebrity`).
*   `dao` : Interfaces pour l'accès aux données.

## 🚀 Installation et Configuration

1.  Clonez le dépôt.
2.  Ouvrez le projet dans **Android Studio**.
3.  Synchronisez le projet avec les fichiers Gradle.
4.  Lancez l'application sur un émulateur ou un appareil physique (Android 7.0+).

---
*Développé dans le cadre du projet LAB7DEV.*

# demo   

https://github.com/ABDONOKRA/developementmobile-lab7x/issues/1
