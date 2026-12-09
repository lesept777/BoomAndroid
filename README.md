# BOOM — application Android de test

Application native minimale en Kotlin.

## Fonctionnement
- Fond blanc.
- Bouton circulaire rouge, de diamètre égal à un tiers de la largeur de l'écran.
- Bouton placé au centre de l'écran.
- Chaque clic affiche ou masque le texte **BOOM!** sous le bouton.

## Obtenir l'APK sans installer Android Studio ni Gradle

Le projet contient un workflow GitHub Actions qui compile l'application dans le cloud.

1. Crée un dépôt GitHub vide nommé `BoomAndroid`.
2. Dans le dépôt, utilise **Add file > Upload files** et dépose le contenu de ce dossier (y compris le dossier caché `.github`).
3. Valide l'envoi sur la branche `main`.
4. Ouvre l'onglet **Actions** du dépôt. Le workflow **Build Android APK** se lance automatiquement.
5. Quand il est terminé avec succès, ouvre son exécution et télécharge l'artefact **BOOM-apk** dans la section **Artifacts**.
6. Décompresse l'artefact : il contient `app-debug.apk`.

Sur le téléphone, ouvre le fichier APK téléchargé et autorise si nécessaire l'installation depuis cette source.

## Détails techniques
- Android Gradle Plugin 8.7.3
- Kotlin 2.0.21
- Java 17
- Compile SDK 35
- Minimum Android 6.0 (API 23)
