import colorKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Color.kt?raw';
import typeKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Type.kt?raw';
import shapeKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Shape.kt?raw';
import glassConfigKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/GlassConfig.kt?raw';
import themeKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Theme.kt?raw';
import motionKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/motion/FamsMotion.kt?raw';
import glassSurfaceKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/GlassSurface.kt?raw';
import glassButtonKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/GlassButton.kt?raw';
import botIndicatorKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/BotStatusIndicator.kt?raw';
import glassNavBarKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/GlassNavigationBar.kt?raw';
import mainMenuSheetKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/MainMenuSheet.kt?raw';
import homeScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/home/HomeScreen.kt?raw';
import homeVmKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/home/HomeViewModel.kt?raw';
import browserScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/browser/BrowserScreen.kt?raw';
import browserVmKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/browser/BrowserViewModel.kt?raw';
import automationScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/automation/AutomationScreen.kt?raw';
import automationVmKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/automation/AutomationViewModel.kt?raw';
import historyScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/history/HistoryScreen.kt?raw';
import historyVmKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/history/HistoryViewModel.kt?raw';
import guideScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/guide/GuideScreen.kt?raw';
import settingsScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/settings/SettingsScreen.kt?raw';
import settingsVmKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/settings/SettingsViewModel.kt?raw';
import aboutScreenKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/about/AboutScreen.kt?raw';
import navGraphKt from '@/android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/navigation/FamsNavGraph.kt?raw';
import appContainerKt from '@/android/app/src/main/kotlin/com/cryptomg/famsbot/app/di/AppContainer.kt?raw';
import mainActivityKt from '@/android/app/src/main/kotlin/com/cryptomg/famsbot/app/MainActivity.kt?raw';
import appBuildGradle from '@/android/app/build.gradle.kts?raw';
import androidManifest from '@/android/app/src/main/AndroidManifest.xml?raw';
import schedulerStateKt from '@/android/domain/src/main/kotlin/com/cryptomg/famsbot/domain/state/SchedulerState.kt?raw';
import defaultSchedulerKt from '@/android/engine/src/main/kotlin/com/cryptomg/famsbot/engine/scheduler/DefaultTaskScheduler.kt?raw';
import dataStoreRepoKt from '@/android/data/src/main/kotlin/com/cryptomg/famsbot/data/prefs/DataStoreSettingsRepository.kt?raw';
import roomDbKt from '@/android/data/src/main/kotlin/com/cryptomg/famsbot/data/local/db/FamsBotDatabase.kt?raw';
import libsToml from '@/android/gradle/libs.versions.toml?raw';
import settingsGradle from '@/android/settings.gradle.kts?raw';
import uiBuildGradle from '@/android/ui/build.gradle.kts?raw';
import monochromeXml from '@/android/ui/src/main/res/drawable/ic_fams_bot_monochrome.xml?raw';

import type { SchedulerState, TaskCategory } from '../types/famsTypes';

export const FAMS_ASSETS = {
  orangeLogo: '/src/assets/images/fams_bot_orange_logo_1798792764428.jpg',
  launcherIcon: '/src/assets/images/fams_bot_launcher_icon_1798792763534.jpg',
  originalLogo: '/assets/aistudio/Logo_futuriste_FAMS_BOT_au_n_on_6da0e130.png',
};

export const ALL_CATEGORIES: TaskCategory[] = [
  'YouTube',
  'TikTok',
  'Instagram',
  'Facebook',
  'Autres',
];

export const COLOR_TOKENS = [
  { name: 'Orange Principal', token: 'FamsColors.OrangePrimary', hex: '#FF6B1A', role: 'Action principale, marque' },
  { name: 'Orange Lumineux', token: 'FamsColors.OrangeGlow', hex: '#FF8F3F', role: 'Accent, reflet actif, animation' },
  { name: 'Orange Profond', token: 'FamsColors.OrangeDeep', hex: '#D94F08', role: 'Base dégradé bouton & bordure' },
  { name: 'Blanc Pur', token: 'FamsColors.White', hex: '#FFFFFF', role: 'Couleur secondaire, contrastes forts' },
  { name: 'Texte Principal', token: 'FamsColors.TextPrimary', hex: '#F4F5F7', role: 'Titres et valeurs clés' },
  { name: 'Gris Neutre', token: 'FamsColors.TextSecondary', hex: '#A0A6B2', role: 'Descriptions et textes secondaires' },
  { name: 'Noir Charbon', token: 'FamsColors.CharcoalCanvas', hex: '#0E0F12', role: 'Arrière-plan sombre principal' },
  { name: 'Charbon Profond', token: 'FamsColors.CharcoalDeep', hex: '#13151A', role: 'Surface de structure' },
  { name: 'Charbon Élevé', token: 'FamsColors.CharcoalElevated', hex: '#191C22', role: 'Surface de repli mode léger' },
];

export const GUIDE_SECTIONS = [
  {
    id: 'connect',
    title: '1. Connecter votre compte Fams Up',
    body: 'Ouvrez l’onglet Navigateur puis connectez-vous directement sur https://famsuptasks.com/dashboard/tasks. La session reste strictement stockée en local sur votre appareil.',
  },
  {
    id: 'categories',
    title: '2. Sélectionner les catégories',
    body: 'Dans Automatisation ou Paramètres, cochez uniquement les plateformes que vous souhaitez surveiller (YouTube, TikTok, Instagram, Facebook, Autres). Les catégories inconnues sont isolées sans sélection automatique risquée.',
  },
  {
    id: 'detection',
    title: '3. Fonctionnement de la détection',
    body: 'Le module TaskDetector lira la liste visible sur Fams Up, repérera See All et Start Task, puis créera des fiches structurées sans inventer de données manquantes.',
  },
  {
    id: 'instructions',
    title: '4. Analyse des instructions',
    body: 'InstructionReader classera chaque opération en trois catégories : opération administrative automatisable, action nécessitant votre intervention, ou action non prise en charge.',
  },
  {
    id: 'screenshots',
    title: '5. Captures d’écran authentiques',
    body: 'ScreenshotManager masquera temporairement les contrôles FAMS BOT avant la capture, vérifiera l’intégrité PNG/JPEG et restaurera immédiatement l’interface.',
  },
  {
    id: 'history',
    title: '6. Consulter l’historique',
    body: 'Chaque mission détectée, terminée, interrompue ou échouée sera conservée localement dans la base Room avec la date, les captures associées et les éventuelles erreurs.',
  },
  {
    id: 'stop',
    title: '7. Mettre en pause ou arrêter',
    body: 'Utilisez Pause pour suspendre temporairement la file ou Stop Bot pour interrompre proprement le moteur. Aucune mission n’est marquée terminée sans confirmation réelle.',
  },
  {
    id: 'errors',
    title: '8. Résoudre les erreurs',
    body: 'En cas de session expirée, bouton introuvable ou changement de structure du site, un message explicite indiquera le module concerné et l’action corrective recommandée.',
  },
];

export const SCHEDULER_STATES_INFO: Array<{ state: SchedulerState; note: string }> = [
  { state: 'IDLE', note: 'Moteur arrêté, aucune activité WebView' },
  { state: 'SCANNING', note: 'Lecture de la liste des tâches Fams Up' },
  { state: 'DETECTING', note: 'Extraction des titres, catégories et liens' },
  { state: 'ANALYZING', note: 'Lecture et classification des instructions' },
  { state: 'RUNNING', note: 'Exécution des opérations administratives autorisées' },
  { state: 'WAITING_USER', note: 'Pause en attente d’une action humaine' },
  { state: 'CAPTURING', note: 'Capture d’écran sans overlay FAMS BOT' },
  { state: 'PROOF_READY', note: 'Preuves vérifiées et prêtes à valider' },
  { state: 'COMPLETED', note: 'Confirmation réelle enregistrée dans Room' },
  { state: 'FAILED', note: 'Erreur technique tracée avec diagnostic' },
  { state: 'PAUSED', note: 'Session suspendue manuellement' },
];

export interface CodeFileEntry {
  id: string;
  label: string;
  path: string;
  language: string;
  module: string;
  content: string;
}

export const GENERATED_CODE_FILES: CodeFileEntry[] = [
  { id: 'mainactivity', label: 'MainActivity.kt', path: 'android/app/src/main/kotlin/com/cryptomg/famsbot/app/MainActivity.kt', language: 'Kotlin', module: ':app', content: mainActivityKt },
  { id: 'appcontainer', label: 'AppContainer.kt', path: 'android/app/src/main/kotlin/com/cryptomg/famsbot/app/di/AppContainer.kt', language: 'Kotlin', module: ':app', content: appContainerKt },
  { id: 'navgraph', label: 'FamsNavGraph.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/navigation/FamsNavGraph.kt', language: 'Kotlin', module: ':ui', content: navGraphKt },
  { id: 'homescreen', label: 'HomeScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/home/HomeScreen.kt', language: 'Kotlin', module: ':ui', content: homeScreenKt },
  { id: 'homevm', label: 'HomeViewModel.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/home/HomeViewModel.kt', language: 'Kotlin', module: ':ui', content: homeVmKt },
  { id: 'browserscreen', label: 'BrowserScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/browser/BrowserScreen.kt', language: 'Kotlin', module: ':ui', content: browserScreenKt },
  { id: 'browservm', label: 'BrowserViewModel.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/browser/BrowserViewModel.kt', language: 'Kotlin', module: ':ui', content: browserVmKt },
  { id: 'automationscreen', label: 'AutomationScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/automation/AutomationScreen.kt', language: 'Kotlin', module: ':ui', content: automationScreenKt },
  { id: 'automationvm', label: 'AutomationViewModel.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/automation/AutomationViewModel.kt', language: 'Kotlin', module: ':ui', content: automationVmKt },
  { id: 'historyscreen', label: 'HistoryScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/history/HistoryScreen.kt', language: 'Kotlin', module: ':ui', content: historyScreenKt },
  { id: 'historyvm', label: 'HistoryViewModel.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/history/HistoryViewModel.kt', language: 'Kotlin', module: ':ui', content: historyVmKt },
  { id: 'guidescreen', label: 'GuideScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/guide/GuideScreen.kt', language: 'Kotlin', module: ':ui', content: guideScreenKt },
  { id: 'settingsscreen', label: 'SettingsScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/settings/SettingsScreen.kt', language: 'Kotlin', module: ':ui', content: settingsScreenKt },
  { id: 'settingsvm', label: 'SettingsViewModel.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/settings/SettingsViewModel.kt', language: 'Kotlin', module: ':ui', content: settingsVmKt },
  { id: 'aboutscreen', label: 'AboutScreen.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/about/AboutScreen.kt', language: 'Kotlin', module: ':ui', content: aboutScreenKt },
  { id: 'mainmenu', label: 'MainMenuSheet.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/MainMenuSheet.kt', language: 'Kotlin', module: ':ui', content: mainMenuSheetKt },
  { id: 'defaultscheduler', label: 'DefaultTaskScheduler.kt', path: 'android/engine/src/main/kotlin/com/cryptomg/famsbot/engine/scheduler/DefaultTaskScheduler.kt', language: 'Kotlin', module: ':engine', content: defaultSchedulerKt },
  { id: 'datastore', label: 'DataStoreSettingsRepository.kt', path: 'android/data/src/main/kotlin/com/cryptomg/famsbot/data/prefs/DataStoreSettingsRepository.kt', language: 'Kotlin', module: ':data', content: dataStoreRepoKt },
  { id: 'roomdb', label: 'FamsBotDatabase.kt', path: 'android/data/src/main/kotlin/com/cryptomg/famsbot/data/local/db/FamsBotDatabase.kt', language: 'Kotlin', module: ':data', content: roomDbKt },
  { id: 'schedulerstate', label: 'SchedulerState.kt', path: 'android/domain/src/main/kotlin/com/cryptomg/famsbot/domain/state/SchedulerState.kt', language: 'Kotlin', module: ':domain', content: schedulerStateKt },
  { id: 'color', label: 'Color.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Color.kt', language: 'Kotlin', module: ':ui', content: colorKt },
  { id: 'type', label: 'Type.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Type.kt', language: 'Kotlin', module: ':ui', content: typeKt },
  { id: 'shape', label: 'Shape.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Shape.kt', language: 'Kotlin', module: ':ui', content: shapeKt },
  { id: 'glassconfig', label: 'GlassConfig.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/GlassConfig.kt', language: 'Kotlin', module: ':ui', content: glassConfigKt },
  { id: 'theme', label: 'Theme.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/theme/Theme.kt', language: 'Kotlin', module: ':ui', content: themeKt },
  { id: 'motion', label: 'FamsMotion.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/motion/FamsMotion.kt', language: 'Kotlin', module: ':ui', content: motionKt },
  { id: 'glasssurface', label: 'GlassSurface.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/GlassSurface.kt', language: 'Kotlin', module: ':ui', content: glassSurfaceKt },
  { id: 'glassbutton', label: 'GlassButton.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/GlassButton.kt', language: 'Kotlin', module: ':ui', content: glassButtonKt },
  { id: 'indicator', label: 'BotStatusIndicator.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/BotStatusIndicator.kt', language: 'Kotlin', module: ':ui', content: botIndicatorKt },
  { id: 'navbar', label: 'GlassNavigationBar.kt', path: 'android/ui/src/main/kotlin/com/cryptomg/famsbot/ui/components/GlassNavigationBar.kt', language: 'Kotlin', module: ':ui', content: glassNavBarKt },
  { id: 'appbuild', label: 'app/build.gradle.kts', path: 'android/app/build.gradle.kts', language: 'Kotlin DSL', module: ':app', content: appBuildGradle },
  { id: 'manifest', label: 'AndroidManifest.xml', path: 'android/app/src/main/AndroidManifest.xml', language: 'XML', module: ':app', content: androidManifest },
  { id: 'monochrome', label: 'ic_fams_bot_monochrome.xml', path: 'android/ui/src/main/res/drawable/ic_fams_bot_monochrome.xml', language: 'XML', module: ':ui', content: monochromeXml },
  { id: 'toml', label: 'libs.versions.toml', path: 'android/gradle/libs.versions.toml', language: 'TOML', module: 'Gradle', content: libsToml },
  { id: 'settings', label: 'settings.gradle.kts', path: 'android/settings.gradle.kts', language: 'Kotlin DSL', module: 'Gradle', content: settingsGradle },
  { id: 'uibuild', label: 'ui/build.gradle.kts', path: 'android/ui/build.gradle.kts', language: 'Kotlin DSL', module: ':ui', content: uiBuildGradle },
];
