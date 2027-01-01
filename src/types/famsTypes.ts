export type SchedulerState =
  | 'IDLE'
  | 'SCANNING'
  | 'DETECTING'
  | 'ANALYZING'
  | 'RUNNING'
  | 'WAITING_USER'
  | 'CAPTURING'
  | 'PROOF_READY'
  | 'COMPLETED'
  | 'FAILED'
  | 'PAUSED';

export type FamsDestination =
  | 'home'
  | 'browser'
  | 'automation'
  | 'history'
  | 'guide'
  | 'settings'
  | 'about';

export type WorkbenchSection = 'preview' | 'tokens' | 'identity' | 'code';

export type TaskCategory = 'YouTube' | 'TikTok' | 'Instagram' | 'Facebook' | 'Autres';

export interface SocialPageConfig {
  displayName: string;
  description: string;
  imageUrl: string;
  url: string;
}

export interface GlassPreferences {
  enableRichGlass: boolean;
  reduceMotion: boolean;
}

export const SCHEDULER_LABELS: Record<SchedulerState, string> = {
  IDLE: 'En veille',
  SCANNING: 'Exploration',
  DETECTING: 'Détection',
  ANALYZING: 'Analyse',
  RUNNING: 'En cours',
  WAITING_USER: 'Action requise',
  CAPTURING: 'Capture',
  PROOF_READY: 'Preuves prêtes',
  COMPLETED: 'Terminé',
  FAILED: 'Erreur',
  PAUSED: 'En pause',
};

export const DESTINATION_LABELS: Record<FamsDestination, string> = {
  home: 'Accueil',
  browser: 'Navigateur',
  automation: 'Automatisation',
  history: 'Historique',
  guide: 'Guide d’utilisation',
  settings: 'Paramètres',
  about: 'À propos',
};
