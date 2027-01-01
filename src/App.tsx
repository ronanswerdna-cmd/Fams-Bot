import React, { useEffect, useState } from 'react';
import { AndroidPhonePreview } from './components/AndroidPhonePreview';
import { DesignSystemShowcase } from './components/DesignSystemShowcase';
import { GlassButton, GlassCard } from './components/GlassPrimitives';
import { IdentityShowcase } from './components/IdentityShowcase';
import { KotlinCodeExplorer } from './components/KotlinCodeExplorer';
import { ALL_CATEGORIES, COLOR_TOKENS } from './data/designSystemData';
import type {
  FamsDestination,
  GlassPreferences,
  SchedulerState,
  SocialPageConfig,
  TaskCategory,
  WorkbenchSection,
} from './types/famsTypes';
import { DESTINATION_LABELS } from './types/famsTypes';

const STORAGE_KEYS = {
  glass: 'famsbot_glass_prefs_v1',
  categories: 'famsbot_categories_v1',
  social: 'famsbot_social_page_v1',
};

const DEFAULT_SOCIAL: SocialPageConfig = {
  displayName: '',
  description: '',
  imageUrl: '',
  url: '',
};

const DEFAULT_GLASS: GlassPreferences = {
  enableRichGlass: true,
  reduceMotion: false,
};

function loadFromStorage<T>(key: string, fallback: T): T {
  try {
    const raw = window.localStorage.getItem(key);
    return raw ? (JSON.parse(raw) as T) : fallback;
  } catch {
    return fallback;
  }
}

export default function App() {
  const [section, setSection] = useState<WorkbenchSection>('preview');
  const [activeScreen, setActiveScreen] = useState<FamsDestination>('home');
  const [botState, setBotState] = useState<SchedulerState>('IDLE');
  const [statusMessage, setStatusMessage] = useState<string>(
    'Moteur en veille. Le navigateur Fams Up ne s’ouvre jamais automatiquement au lancement.',
  );

  const [glassPrefs, setGlassPrefs] = useState<GlassPreferences>(() =>
    loadFromStorage<GlassPreferences>(STORAGE_KEYS.glass, DEFAULT_GLASS),
  );
  const [selectedCategories, setSelectedCategories] = useState<TaskCategory[]>(() =>
    loadFromStorage<TaskCategory[]>(STORAGE_KEYS.categories, ALL_CATEGORIES),
  );
  const [socialPage, setSocialPage] = useState<SocialPageConfig>(() =>
    loadFromStorage<SocialPageConfig>(STORAGE_KEYS.social, DEFAULT_SOCIAL),
  );

  useEffect(() => {
    try {
      window.localStorage.setItem(STORAGE_KEYS.glass, JSON.stringify(glassPrefs));
    } catch {
      // Ignore storage quota issues
    }
  }, [glassPrefs]);

  useEffect(() => {
    try {
      window.localStorage.setItem(STORAGE_KEYS.categories, JSON.stringify(selectedCategories));
    } catch {
      // Ignore storage quota issues
    }
  }, [selectedCategories]);

  useEffect(() => {
    try {
      window.localStorage.setItem(STORAGE_KEYS.social, JSON.stringify(socialPage));
    } catch {
      // Ignore storage quota issues
    }
  }, [socialPage]);

  const handleStartBot = () => {
    setBotState('WAITING_USER');
    setStatusMessage(
      'Module TaskDetector et WebView Fams Up prévus aux Étapes 4–5. Aucune tâche fictive n’est exécutée.',
    );
  };

  const handlePauseBot = () => {
    setBotState('PAUSED');
    setStatusMessage('Session mise en pause manuellement.');
  };

  const handleStopBot = () => {
    setBotState('IDLE');
    setStatusMessage(
      'Moteur arrêté proprement. Aucune donnée simulée n’a été enregistrée.',
    );
  };

  const handleToggleCategory = (category: TaskCategory) => {
    setSelectedCategories((prev) =>
      prev.includes(category) ? prev.filter((c) => c !== category) : [...prev, category],
    );
  };

  const navItems: Array<{ id: WorkbenchSection; label: string }> = [
    { id: 'preview', label: 'Aperçu' },
    { id: 'tokens', label: 'Design System' },
    { id: 'identity', label: 'Identité' },
    { id: 'code', label: 'Fichiers Kotlin' },
  ];

  return (
    <div
      className="min-h-screen bg-[#0E0F12] text-[#F4F5F7]"
      style={{
        backgroundImage:
          'radial-gradient(ellipse 65% 45% at 22% 0%, rgba(255, 107, 26, 0.14), transparent 60%), radial-gradient(ellipse 50% 40% at 88% 12%, rgba(255, 143, 63, 0.08), transparent 55%)',
      }}
    >
      {/* Top Bar Contract: exactly 3 zones (wordmark | 4 concise links | 1 primary CTA) */}
      <header className="sticky top-0 z-40 border-b border-white/[0.07] bg-[#0E0F12]/80 backdrop-blur-xl">
        <div className="mx-auto flex h-16 max-w-[1280px] items-center justify-between gap-8 px-5 sm:px-8">
          <a
            href="#top"
            onClick={(e) => {
              e.preventDefault();
              setSection('preview');
              setActiveScreen('home');
            }}
            className="font-display text-lg font-extrabold tracking-tight text-white whitespace-nowrap shrink-0"
          >
            FAMS BOT
          </a>

          <nav
            aria-label="Navigation principale"
            className="hidden md:flex items-center gap-7 text-sm font-medium"
          >
            {navItems.map((item) => {
              const active = section === item.id;
              return (
                <button
                  key={item.id}
                  type="button"
                  onClick={() => setSection(item.id)}
                  className={`whitespace-nowrap shrink-0 cursor-pointer pb-0.5 transition-colors border-b ${
                    active
                      ? 'border-[#FF6B1A] text-white'
                      : 'border-transparent text-[#A0A6B2] hover:text-white'
                  }`}
                >
                  {item.label}
                </button>
              );
            })}
          </nav>

          <div className="flex items-center shrink-0">
            <GlassButton
              type="button"
              reduceMotion={glassPrefs.reduceMotion}
              onClick={() => {
                setSection('preview');
                setActiveScreen('home');
              }}
            >
              Écran d’accueil
            </GlassButton>
          </div>
        </div>

        {/* Compact mobile section switcher */}
        <div className="flex md:hidden items-center gap-1 overflow-x-auto border-t border-white/[0.06] px-4 py-2">
          {navItems.map((item) => {
            const active = section === item.id;
            return (
              <button
                key={item.id}
                type="button"
                onClick={() => setSection(item.id)}
                className={`rounded-[10px] px-3 py-1.5 text-xs font-medium whitespace-nowrap shrink-0 cursor-pointer ${
                  active ? 'bg-[#FF6B1A]/18 text-[#FF8F3F]' : 'text-[#A0A6B2]'
                }`}
              >
                {item.label}
              </button>
            );
          })}
        </div>
      </header>

      <main id="top" className="mx-auto max-w-[1280px] px-5 py-10 sm:px-8 sm:py-12">
        {section === 'preview' && (
          <div className="grid grid-cols-1 items-start gap-10 lg:grid-cols-[minmax(360px,420px)_1fr]">
            {/* Left focal anchor: Real interactive Android UI preview */}
            <AndroidPhonePreview
              activeScreen={activeScreen}
              onNavigate={setActiveScreen}
              botState={botState}
              statusMessage={statusMessage}
              onStartBot={handleStartBot}
              onPauseBot={handlePauseBot}
              onStopBot={handleStopBot}
              glassPrefs={glassPrefs}
              onToggleRichGlass={() =>
                setGlassPrefs((p) => ({ ...p, enableRichGlass: !p.enableRichGlass }))
              }
              onToggleReduceMotion={() =>
                setGlassPrefs((p) => ({ ...p, reduceMotion: !p.reduceMotion }))
              }
              selectedCategories={selectedCategories}
              onToggleCategory={handleToggleCategory}
              socialPage={socialPage}
              onUpdateSocialPage={setSocialPage}
            />

            {/* Right workbench column */}
            <div className="space-y-6">
              <div className="space-y-3">
                <p className="text-sm text-[#FF8F3F]">
                  Étape 2 · Design System et premières pages
                </p>
                <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-[40px] sm:leading-[1.12] [text-wrap:balance]">
                  FAMS BOT en orange, blanc et noir charbon
                </h1>
                <p className="max-w-2xl text-base leading-relaxed text-[#A0A6B2]">
                  Aperçu interactif fidèle aux composants Jetpack Compose générés dans{' '}
                  <span className="font-mono text-sm text-[#F4F5F7]">android/ui/</span>.
                  Testez les boutons, le menu principal, le mode léger sans flou et les 7
                  écrans sans données fictives.
                </p>
              </div>

              {/* Screen switcher */}
              <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-5 space-y-3">
                <p className="font-display text-sm font-semibold text-white">
                  Accès rapide aux 7 pages Android
                </p>
                <div className="grid grid-cols-2 gap-2 sm:grid-cols-4">
                  {(Object.keys(DESTINATION_LABELS) as FamsDestination[]).map((dest) => {
                    const active = activeScreen === dest;
                    return (
                      <button
                        key={dest}
                        type="button"
                        onClick={() => setActiveScreen(dest)}
                        className={`min-h-[40px] rounded-[12px] border px-3 text-xs font-medium whitespace-nowrap truncate cursor-pointer transition-colors ${
                          active
                            ? 'border-[#FF8F3F]/60 bg-[#FF6B1A]/18 text-white'
                            : 'border-white/10 bg-white/[0.03] text-[#A0A6B2] hover:bg-white/[0.07] hover:text-white'
                        }`}
                      >
                        {DESTINATION_LABELS[dest]}
                      </button>
                    );
                  })}
                </div>
              </GlassCard>

              {/* Performance toggles */}
              <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-5 space-y-4">
                <p className="font-display text-sm font-semibold text-white">
                  Options de rendu Glassmorphism
                </p>
                <div className="grid grid-cols-1 gap-3 sm:grid-cols-2">
                  <button
                    type="button"
                    onClick={() =>
                      setGlassPrefs((p) => ({ ...p, enableRichGlass: !p.enableRichGlass }))
                    }
                    className="flex min-h-[58px] items-center justify-between gap-3 rounded-[14px] border border-white/10 bg-white/[0.03] px-4 text-left cursor-pointer hover:border-[#FF8F3F]/40"
                  >
                    <div>
                      <p className="text-sm font-semibold text-white">Rendu vitré</p>
                      <p className="text-xs text-[#A0A6B2]">
                        {glassPrefs.enableRichGlass
                          ? 'Flou réaliste (Android 12+)'
                          : 'Mode léger sans flou'}
                      </p>
                    </div>
                    <span className="text-xs font-semibold text-[#FF8F3F]">
                      {glassPrefs.enableRichGlass ? 'Riche' : 'Léger'}
                    </span>
                  </button>

                  <button
                    type="button"
                    onClick={() =>
                      setGlassPrefs((p) => ({ ...p, reduceMotion: !p.reduceMotion }))
                    }
                    className="flex min-h-[58px] items-center justify-between gap-3 rounded-[14px] border border-white/10 bg-white/[0.03] px-4 text-left cursor-pointer hover:border-[#FF8F3F]/40"
                  >
                    <div>
                      <p className="text-sm font-semibold text-white">Animations</p>
                      <p className="text-xs text-[#A0A6B2]">
                        {glassPrefs.reduceMotion ? 'Réduites (accessibilité)' : 'Légères actives'}
                      </p>
                    </div>
                    <span className="text-xs font-semibold text-[#FF8F3F]">
                      {glassPrefs.reduceMotion ? 'OFF' : 'ON'}
                    </span>
                  </button>
                </div>
              </GlassCard>

              {/* Compact palette strip */}
              <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-5 space-y-4">
                <div className="flex items-baseline justify-between gap-2">
                  <p className="font-display text-sm font-semibold text-white">
                    Palette officielle centralisée
                  </p>
                  <button
                    type="button"
                    onClick={() => setSection('tokens')}
                    className="text-xs font-medium text-[#FF8F3F] hover:underline cursor-pointer"
                  >
                    Tout voir
                  </button>
                </div>
                <div className="grid grid-cols-3 gap-2.5 sm:grid-cols-6">
                  {COLOR_TOKENS.slice(0, 6).map((c) => (
                    <div key={c.token} className="space-y-1.5">
                      <div
                        className="h-10 w-full rounded-[10px] border border-white/15"
                        style={{ backgroundColor: c.hex }}
                      />
                      <p className="truncate font-mono text-[10px] text-[#A0A6B2]">{c.hex}</p>
                    </div>
                  ))}
                </div>
              </GlassCard>

              {/* Quick actions */}
              <div className="flex flex-wrap gap-3">
                <GlassButton
                  type="button"
                  variant="secondary"
                  reduceMotion={glassPrefs.reduceMotion}
                  onClick={() => setSection('identity')}
                >
                  Comparer les logos
                </GlassButton>
                <GlassButton
                  type="button"
                  variant="secondary"
                  reduceMotion={glassPrefs.reduceMotion}
                  onClick={() => setSection('code')}
                >
                  Inspecter les fichiers Kotlin
                </GlassButton>
              </div>
            </div>
          </div>
        )}

        {section === 'tokens' && (
          <DesignSystemShowcase
            glassPrefs={glassPrefs}
            onToggleRichGlass={() =>
              setGlassPrefs((p) => ({ ...p, enableRichGlass: !p.enableRichGlass }))
            }
            onToggleReduceMotion={() =>
              setGlassPrefs((p) => ({ ...p, reduceMotion: !p.reduceMotion }))
            }
          />
        )}

        {section === 'identity' && (
          <IdentityShowcase richGlass={glassPrefs.enableRichGlass} />
        )}

        {section === 'code' && (
          <KotlinCodeExplorer richGlass={glassPrefs.enableRichGlass} />
        )}
      </main>

      <footer className="mt-10 border-t border-white/[0.06]">
        <div className="mx-auto flex max-w-[1280px] flex-wrap items-center justify-between gap-3 px-5 py-6 text-xs text-[#6E7582] sm:px-8">
          <span>FAMS BOT · Version 1.0.0 · Designed &amp; Developed by CRYPTO MG</span>
          <span>Clean Architecture + MVVM · Kotlin &amp; Jetpack Compose · minSdk 26</span>
        </div>
      </footer>
    </div>
  );
}
