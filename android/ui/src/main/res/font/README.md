# Polices locales hors-ligne — FAMS BOT

Pour garantir un rendu identique sans connexion Internet, téléchargez les fichiers `.ttf` officiels depuis Google Fonts (licence OFL) et placez-les dans ce dossier :

- `inter_regular.ttf` (Inter 400)
- `inter_medium.ttf` (Inter 500)
- `inter_semibold.ttf` (Inter 600)
- `inter_bold.ttf` (Inter 700)
- `roboto_regular.ttf` (Roboto 400)
- `roboto_medium.ttf` (Roboto 500)
- `roboto_bold.ttf` (Roboto 700)

Les ressources `R.font.*` sont déjà déclarées dans :
`ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Type.kt`

Ces fichiers ne sont pas générés en binaire factice afin de préserver des fichiers TTF valides et vérifiés lors de la compilation GitHub Actions (Étape 10).
