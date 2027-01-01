import React, { useState } from 'react';
import {
  ChevronDown,
  ChevronUp,
  Compass,
  ExternalLink,
  History,
  Home,
  Info,
  Menu,
  Pause,
  Play,
  Settings,
  ShieldCheck,
  SlidersHorizontal,
  Square,
  X,
  BookOpen,
  Globe,
} from 'lucide-react';
import {
  ALL_CATEGORIES,
  FAMS_ASSETS,
  GUIDE_SECTIONS,
  SCHEDULER_STATES_INFO,
} from '../data/designSystemData';
import type {
  FamsDestination,
  GlassPreferences,
  SchedulerState,
  SocialPageConfig,
  TaskCategory,
} from '../types/famsTypes';
import { DESTINATION_LABELS } from '../types/famsTypes';
import {
  BotStatusIndicator,
  GlassButton,
  GlassCard,
  LogoImage,
} from './GlassPrimitives';

interface AndroidPhonePreviewProps {
  activeScreen: FamsDestination;
  onNavigate: (dest: FamsDestination) => void;
  botState: SchedulerState;
  statusMessage: string;
  onStartBot: () => void;
  onPauseBot: () => void;
  onStopBot: () => void;
  glassPrefs: GlassPreferences;
  onToggleRichGlass: () => void;
  onToggleReduceMotion: () => void;
  selectedCategories: TaskCategory[];
  onToggleCategory: (cat: TaskCategory) => void;
  socialPage: SocialPageConfig;
  onUpdateSocialPage: (next: SocialPageConfig) => void;
}

const PRIMARY_TABS: Array<{ id: FamsDestination; label: string; icon: React.ReactNode }> = [
  { id: 'home', label: 'Accueil', icon: <Home className="h-5 w-5" /> },
  { id: 'browser', label: 'Navigateur', icon: <Globe className="h-5 w-5" /> },
  { id: 'automation', label: 'Automate', icon: <SlidersHorizontal className="h-5 w-5" /> },
  { id: 'history', label: 'Historique', icon: <History className="h-5 w-5" /> },
];

export function AndroidPhonePreview({
  activeScreen,
  onNavigate,
  botState,
  statusMessage,
  onStartBot,
  onPauseBot,
  onStopBot,
  glassPrefs,
  onToggleRichGlass,
  onToggleReduceMotion,
  selectedCategories,
  onToggleCategory,
  socialPage,
  onUpdateSocialPage,
}: AndroidPhonePreviewProps) {
  const [menuOpen, setMenuOpen] = useState(false);
  const [openGuideId, setOpenGuideId] = useState<string>('connect');
  const [socialSavedNote, setSocialSavedNote] = useState(false);

  const handleSelectScreen = (dest: FamsDestination) => {
    setMenuOpen(false);
    onNavigate(dest);
  };

  const isSocialConfigured = Boolean(socialPage.url.trim() && socialPage.displayName.trim());

  const handleOpenSocial = () => {
    if (!isSocialConfigured) {
      onNavigate('settings');
      return;
    }
    const cleanUrl = socialPage.url.trim();
    if (/^https?:\/\//i.test(cleanUrl)) {
      const link = document.createElement('a');
      link.href = cleanUrl;
      link.target = '_blank';
      link.rel = 'noopener noreferrer';
      link.click();
    }
  };

  return (
    <div className="mx-auto w-full max-w-[392px]">
      {/* Thin commercial smartphone frame */}
      <div className="relative rounded-[44px] border border-white/15 bg-[#090A0D] p-[10px] shadow-[0_30px_90px_-20px_rgba(0,0,0,0.9)]">
        <div
          className="relative flex h-[760px] flex-col overflow-hidden rounded-[34px] bg-[#0E0F12]"
          style={{
            backgroundImage: glassPrefs.enableRichGlass
              ? 'radial-gradient(circle at 50% 6%, rgba(255,107,26,0.22), transparent 44%), radial-gradient(circle at 90% 82%, rgba(255,143,63,0.10), transparent 36%)'
              : 'none',
          }}
        >
          {/* Compact Android status bar */}
          <div className="flex shrink-0 items-center justify-between px-6 pt-3 pb-1 text-[11px] font-medium text-[#A0A6B2] tabular-nums">
            <span>09:41</span>
            <div className="h-4 w-20 rounded-full bg-black/80" aria-hidden="true" />
            <span>5G · 92%</span>
          </div>

          {/* Compact mobile top bar */}
          <div className="flex shrink-0 items-center justify-between px-5 py-2.5">
            <div className="min-w-0">
              <p className="truncate font-display text-[17px] font-bold tracking-tight text-[#F4F5F7]">
                {activeScreen === 'home' ? 'FAMS BOT' : DESTINATION_LABELS[activeScreen]}
              </p>
            </div>
            <button
              type="button"
              onClick={() => setMenuOpen(true)}
              aria-label="Ouvrir le menu principal"
              className="flex min-h-[44px] min-w-[44px] items-center justify-center rounded-[12px] text-[#F4F5F7] hover:bg-white/10 focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-[#FF8F3F] cursor-pointer"
            >
              <Menu className="h-5 w-5" />
            </button>
          </div>

          {/* Scrollable screen viewport */}
          <div
            key={activeScreen}
            className={`fams-scroll flex-1 overflow-y-auto px-4 pb-24 ${
              glassPrefs.reduceMotion ? '' : 'fams-enter'
            }`}
          >
            {activeScreen === 'home' && (
              <div className="space-y-4 pt-1">
                <GlassCard richGlass={glassPrefs.enableRichGlass} accent className="p-5">
                  <div className="flex flex-col items-center text-center">
                    <LogoImage
                      src={FAMS_ASSETS.orangeLogo}
                      alt="Logo officiel FAMS BOT orange et blanc"
                      className="h-28 w-28 rounded-[22px] shadow-[0_12px_28px_-10px_rgba(255,107,26,0.45)]"
                    />
                    <h2 className="mt-3.5 font-display text-[24px] font-extrabold tracking-tight text-white">
                      FAMS BOT
                    </h2>
                    <p className="mt-1 text-xs text-[#A0A6B2]">
                      Version 1.0.0 · Designed &amp; Developed by CRYPTO MG
                    </p>

                    <div className="mt-3">
                      <BotStatusIndicator
                        state={botState}
                        reduceMotion={glassPrefs.reduceMotion}
                      />
                    </div>

                    <p className="mt-2.5 max-w-[280px] text-xs leading-relaxed text-[#C2C7D0]">
                      {statusMessage}
                    </p>

                    <div className="mt-4 w-full space-y-2.5">
                      <GlassButton
                        type="button"
                        fullWidth
                        reduceMotion={glassPrefs.reduceMotion}
                        onClick={onStartBot}
                      >
                        <Play className="h-4 w-4" />
                        <span>START BOT</span>
                      </GlassButton>
                      <div className="grid grid-cols-2 gap-2.5">
                        <GlassButton
                          type="button"
                          variant="secondary"
                          reduceMotion={glassPrefs.reduceMotion}
                          onClick={onPauseBot}
                        >
                          <Pause className="h-4 w-4" />
                          <span>PAUSE</span>
                        </GlassButton>
                        <GlassButton
                          type="button"
                          variant="danger"
                          reduceMotion={glassPrefs.reduceMotion}
                          onClick={onStopBot}
                        >
                          <Square className="h-3.5 w-3.5" />
                          <span>STOP BOT</span>
                        </GlassButton>
                      </div>
                    </div>
                  </div>
                </GlassCard>

                {/* Honest real 0 counters */}
                <div className="space-y-2.5">
                  <div className="flex items-baseline justify-between px-1">
                    <h3 className="font-display text-sm font-semibold text-[#F4F5F7]">
                      Suivi réel des tâches
                    </h3>
                    <span className="text-[11px] text-[#8E95A2]">Base locale</span>
                  </div>
                  <div className="grid grid-cols-2 gap-2.5">
                    {[
                      { label: 'Détectées', value: 0 },
                      { label: 'Terminées', value: 0 },
                      { label: 'En attente', value: 0 },
                      { label: 'Intervention', value: 0 },
                    ].map((stat) => (
                      <GlassCard
                        key={stat.label}
                        richGlass={glassPrefs.enableRichGlass}
                        className="p-3.5"
                      >
                        <p className="font-display text-[24px] font-bold leading-none text-white tabular-nums">
                          {stat.value}
                        </p>
                        <p className="mt-1.5 text-xs text-[#A0A6B2]">{stat.label}</p>
                      </GlassCard>
                    ))}
                  </div>
                </div>

                {/* Configurable official creator social page */}
                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4">
                  <div className="flex items-start gap-3">
                    {socialPage.imageUrl.trim() ? (
                      <LogoImage
                        src={socialPage.imageUrl.trim()}
                        alt={socialPage.displayName || 'Page officielle'}
                        className="h-11 w-11 shrink-0 rounded-[12px]"
                      />
                    ) : (
                      <div className="flex h-11 w-11 shrink-0 items-center justify-center rounded-[12px] bg-[#FF6B1A]/15 text-sm font-bold text-[#FF8F3F]">
                        CM
                      </div>
                    )}
                    <div className="min-w-0 flex-1">
                      <p className="truncate font-display text-sm font-semibold text-white">
                        {socialPage.displayName.trim() || 'Page officielle à configurer'}
                      </p>
                      <p className="mt-0.5 text-xs leading-relaxed text-[#A0A6B2]">
                        {socialPage.description.trim() ||
                          'Modifiez le nom, la photo, la description et l’URL depuis Paramètres.'}
                      </p>
                    </div>
                  </div>
                  <div className="mt-3">
                    <GlassButton
                      type="button"
                      variant="secondary"
                      fullWidth
                      reduceMotion={glassPrefs.reduceMotion}
                      onClick={handleOpenSocial}
                    >
                      <ExternalLink className="h-4 w-4" />
                      <span>{isSocialConfigured ? 'S’ABONNER' : 'Configurer la page'}</span>
                    </GlassButton>
                  </div>
                </GlassCard>
              </div>
            )}

            {activeScreen === 'browser' && (
              <div className="space-y-4 pt-1">
                <GlassCard richGlass={glassPrefs.enableRichGlass} accent className="p-5">
                  <p className="text-xs text-[#FF8F3F]">Étape 4 prévue</p>
                  <h2 className="mt-1 font-display text-lg font-bold text-white">
                    Navigateur WebView Fams Up
                  </h2>
                  <p className="mt-2 text-xs leading-relaxed text-[#C2C7D0]">
                    Ce module n’est pas ouvert automatiquement au lancement afin d’économiser
                    la mémoire et la batterie. Il intégrera le site cible ci-dessous dans une
                    WebView Android durcie.
                  </p>
                  <div className="mt-3 rounded-[12px] bg-black/35 px-3 py-2.5 font-mono text-[11px] text-[#F4F5F7] break-all">
                    https://famsuptasks.com/dashboard/tasks
                  </div>
                </GlassCard>

                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4 space-y-2.5">
                  <h3 className="font-display text-sm font-semibold text-white">
                    Garanties de sécurité prévues
                  </h3>
                  <ul className="space-y-2 text-xs text-[#A0A6B2]">
                    <li>· Connexion HTTPS obligatoire (TLS jamais contourné)</li>
                    <li>· Accès fichiers désactivé (allowFileAccess = false)</li>
                    <li>· Session conservée uniquement en local</li>
                    <li>· Aucun identifiant envoyé à un serveur externe</li>
                  </ul>
                </GlassCard>

                <GlassButton
                  type="button"
                  variant="secondary"
                  fullWidth
                  reduceMotion={glassPrefs.reduceMotion}
                  onClick={() => onNavigate('home')}
                >
                  Retour à l’accueil
                </GlassButton>
              </div>
            )}

            {activeScreen === 'automation' && (
              <div className="space-y-4 pt-1">
                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4">
                  <p className="text-xs text-[#FF8F3F]">Étapes 5–6 prévues</p>
                  <h2 className="mt-1 font-display text-base font-bold text-white">
                    Catégories surveillées
                  </h2>
                  <p className="mt-1 text-xs leading-relaxed text-[#A0A6B2]">
                    Vos choix sont mémorisés dès maintenant et seront utilisés par TaskFilter.
                  </p>
                  <div className="mt-3 grid grid-cols-2 gap-2">
                    {ALL_CATEGORIES.map((category) => {
                      const active = selectedCategories.includes(category);
                      return (
                        <button
                          key={category}
                          type="button"
                          onClick={() => onToggleCategory(category)}
                          className={`min-h-[42px] rounded-[12px] px-3 text-xs font-semibold cursor-pointer border transition-colors ${
                            active
                              ? 'border-[#FF8F3F]/60 bg-[#FF6B1A]/20 text-white'
                              : 'border-white/10 bg-white/[0.03] text-[#A0A6B2] hover:bg-white/[0.07]'
                          }`}
                        >
                          {category}
                        </button>
                      );
                    })}
                  </div>
                </GlassCard>

                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4 space-y-2.5">
                  <h3 className="font-display text-sm font-semibold text-white">
                    Cycle d’états du moteur (11 états)
                  </h3>
                  <div className="divide-y divide-white/[0.06]">
                    {SCHEDULER_STATES_INFO.map((item) => (
                      <div key={item.state} className="py-2">
                        <p className="font-mono text-[11px] font-medium text-[#FF8F3F]">
                          {item.state}
                        </p>
                        <p className="text-xs text-[#A0A6B2]">{item.note}</p>
                      </div>
                    ))}
                  </div>
                </GlassCard>
              </div>
            )}

            {activeScreen === 'history' && (
              <div className="space-y-4 pt-1">
                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-6 text-center">
                  <Compass className="mx-auto h-8 w-8 text-[#FF8F3F]" />
                  <h2 className="mt-3 font-display text-base font-bold text-white">
                    Aucune mission enregistrée
                  </h2>
                  <p className="mt-1.5 text-xs leading-relaxed text-[#A0A6B2]">
                    Aucune donnée fictive n’est affichée. La base Room enregistrera ici vos
                    missions détectées, preuves et erreurs à partir des étapes suivantes.
                  </p>
                </GlassCard>
              </div>
            )}

            {activeScreen === 'guide' && (
              <div className="space-y-2.5 pt-1">
                <p className="px-1 text-xs leading-relaxed text-[#A0A6B2]">
                  Mode d’emploi complet intégré hors-ligne pour prendre en main FAMS BOT.
                </p>
                {GUIDE_SECTIONS.map((section) => {
                  const open = openGuideId === section.id;
                  return (
                    <GlassCard
                      key={section.id}
                      richGlass={glassPrefs.enableRichGlass}
                      accent={open}
                      className="overflow-hidden"
                    >
                      <button
                        type="button"
                        onClick={() => setOpenGuideId(open ? '' : section.id)}
                        className="flex min-h-[48px] w-full items-center justify-between gap-2 px-4 py-3 text-left text-xs font-semibold text-white cursor-pointer"
                      >
                        <span>{section.title}</span>
                        {open ? (
                          <ChevronUp className="h-4 w-4 shrink-0 text-[#FF8F3F]" />
                        ) : (
                          <ChevronDown className="h-4 w-4 shrink-0 text-[#A0A6B2]" />
                        )}
                      </button>
                      {open && (
                        <div className="border-t border-white/[0.06] px-4 py-3 text-xs leading-relaxed text-[#C2C7D0]">
                          {section.body}
                        </div>
                      )}
                    </GlassCard>
                  );
                })}
              </div>
            )}

            {activeScreen === 'settings' && (
              <div className="space-y-4 pt-1">
                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4 space-y-3">
                  <h2 className="font-display text-sm font-semibold text-white">
                    Apparence &amp; performances
                  </h2>
                  <button
                    type="button"
                    onClick={onToggleRichGlass}
                    className="flex min-h-[48px] w-full items-center justify-between rounded-[12px] bg-white/[0.04] px-3 py-2.5 text-left cursor-pointer hover:bg-white/[0.08]"
                  >
                    <div>
                      <p className="text-xs font-semibold text-white">Flou Glassmorphism</p>
                      <p className="text-[11px] text-[#A0A6B2]">
                        {glassPrefs.enableRichGlass
                          ? 'Activé (Android 12+)'
                          : 'Mode léger sans flou'}
                      </p>
                    </div>
                    <span className="text-xs font-semibold text-[#FF8F3F]">
                      {glassPrefs.enableRichGlass ? 'Riche' : 'Léger'}
                    </span>
                  </button>

                  <button
                    type="button"
                    onClick={onToggleReduceMotion}
                    className="flex min-h-[48px] w-full items-center justify-between rounded-[12px] bg-white/[0.04] px-3 py-2.5 text-left cursor-pointer hover:bg-white/[0.08]"
                  >
                    <div>
                      <p className="text-xs font-semibold text-white">Réduire les animations</p>
                      <p className="text-[11px] text-[#A0A6B2]">
                        Économie batterie &amp; confort visuel
                      </p>
                    </div>
                    <span className="text-xs font-semibold text-[#FF8F3F]">
                      {glassPrefs.reduceMotion ? 'Actif' : 'Standard'}
                    </span>
                  </button>
                </GlassCard>

                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4 space-y-3">
                  <h2 className="font-display text-sm font-semibold text-white">
                    Page sociale officielle
                  </h2>
                  <label className="block space-y-1">
                    <span className="text-[11px] text-[#A0A6B2]">Nom de la page</span>
                    <input
                      type="text"
                      value={socialPage.displayName}
                      onChange={(e) => {
                        setSocialSavedNote(false);
                        onUpdateSocialPage({ ...socialPage, displayName: e.target.value });
                      }}
                      placeholder="Ex. : CRYPTO MG Officiel"
                      className="w-full rounded-[10px] border border-white/15 bg-black/35 px-3 py-2 text-xs text-white placeholder:text-[#6E7582] focus:border-[#FF8F3F] focus:outline-none"
                    />
                  </label>
                  <label className="block space-y-1">
                    <span className="text-[11px] text-[#A0A6B2]">Description</span>
                    <textarea
                      rows={2}
                      value={socialPage.description}
                      onChange={(e) => {
                        setSocialSavedNote(false);
                        onUpdateSocialPage({ ...socialPage, description: e.target.value });
                      }}
                      placeholder="Message d’accueil court"
                      className="w-full rounded-[10px] border border-white/15 bg-black/35 px-3 py-2 text-xs text-white placeholder:text-[#6E7582] focus:border-[#FF8F3F] focus:outline-none"
                    />
                  </label>
                  <label className="block space-y-1">
                    <span className="text-[11px] text-[#A0A6B2]">URL officielle (https://)</span>
                    <input
                      type="url"
                      value={socialPage.url}
                      onChange={(e) => {
                        setSocialSavedNote(false);
                        onUpdateSocialPage({ ...socialPage, url: e.target.value });
                      }}
                      placeholder="https://..."
                      className="w-full rounded-[10px] border border-white/15 bg-black/35 px-3 py-2 text-xs text-white placeholder:text-[#6E7582] focus:border-[#FF8F3F] focus:outline-none"
                    />
                  </label>
                  <GlassButton
                    type="button"
                    variant="secondary"
                    fullWidth
                    reduceMotion={glassPrefs.reduceMotion}
                    onClick={() => setSocialSavedNote(true)}
                  >
                    Enregistrer la configuration
                  </GlassButton>
                  {socialSavedNote && (
                    <p className="text-center text-[11px] text-emerald-400">
                      Préférences enregistrées localement.
                    </p>
                  )}
                </GlassCard>

                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4">
                  <h2 className="font-display text-sm font-semibold text-white">
                    Mises à jour de l’application
                  </h2>
                  <p className="mt-1 text-xs text-[#A0A6B2]">
                    Version installée : 1.0.0 · Canal Play Store et APK direct prévus à l’Étape 8.
                  </p>
                </GlassCard>
              </div>
            )}

            {activeScreen === 'about' && (
              <div className="space-y-4 pt-1">
                <GlassCard richGlass={glassPrefs.enableRichGlass} accent className="p-5 text-center">
                  <LogoImage
                    src={FAMS_ASSETS.launcherIcon}
                    alt="Icône Android FAMS BOT"
                    className="mx-auto h-20 w-20 rounded-[20px]"
                  />
                  <h2 className="mt-3 font-display text-xl font-bold text-white">FAMS BOT</h2>
                  <p className="mt-1 text-xs text-[#A0A6B2]">Version 1.0.0 · minSdk 26</p>
                  <p className="mt-2 text-xs font-semibold text-[#FF8F3F]">
                    Designed &amp; Developed by CRYPTO MG
                  </p>
                </GlassCard>

                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4 space-y-2 text-xs text-[#A0A6B2]">
                  <p className="font-display text-sm font-semibold text-white">
                    Architecture validée
                  </p>
                  <p>· Kotlin, Jetpack Compose, Material 3</p>
                  <p>· Clean Architecture + MVVM + AppContainer</p>
                  <p>· WebView, Room, DataStore, WorkManager</p>
                  <p>· Logo original bleu/violet préservé dans les ressources</p>
                </GlassCard>

                <GlassCard richGlass={glassPrefs.enableRichGlass} className="p-4">
                  <div className="flex items-center gap-2 text-xs font-semibold text-white">
                    <ShieldCheck className="h-4 w-4 text-[#FF8F3F]" />
                    <span>Sécurité &amp; transparence</span>
                  </div>
                  <p className="mt-1.5 text-xs leading-relaxed text-[#A0A6B2]">
                    Google Play Protect reste activé. Aucune interaction sociale artificielle
                    rémunérée n’est automatisée.
                  </p>
                </GlassCard>
              </div>
            )}
          </div>

          {/* Bottom thumb-zone Glass Navigation Bar */}
          <div className="pointer-events-none absolute right-3 bottom-3 left-3 z-20">
            <nav
              aria-label="Navigation principale Android"
              className={`pointer-events-auto grid grid-cols-4 items-center rounded-[22px] p-1.5 ${
                glassPrefs.enableRichGlass ? 'fams-glass' : 'fams-glass-lite'
              }`}
            >
              {PRIMARY_TABS.map((tab) => {
                const selected = activeScreen === tab.id;
                return (
                  <button
                    key={tab.id}
                    type="button"
                    onClick={() => handleSelectScreen(tab.id)}
                    className={`flex min-h-[48px] flex-col items-center justify-center gap-0.5 rounded-[14px] text-[10px] font-medium cursor-pointer focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-[#FF8F3F] ${
                      selected
                        ? 'bg-[#FF6B1A]/15 text-[#FF8F3F]'
                        : 'text-[#A0A6B2] hover:text-white'
                    }`}
                  >
                    {tab.icon}
                    <span className="whitespace-nowrap">{tab.label}</span>
                  </button>
                );
              })}
            </nav>
          </div>

          {/* Slide-up Main Menu Sheet for all 7 pages */}
          {menuOpen && (
            <div className="absolute inset-0 z-30 flex items-end bg-black/60 backdrop-blur-[4px]">
              <div
                className={`w-full rounded-t-[28px] p-5 ${
                  glassPrefs.enableRichGlass ? 'fams-glass' : 'fams-glass-lite'
                }`}
              >
                <div className="mx-auto mb-3 h-1 w-10 rounded-full bg-white/25" />
                <div className="mb-3 flex items-center justify-between">
                  <p className="font-display text-base font-bold text-white">Menu principal</p>
                  <button
                    type="button"
                    onClick={() => setMenuOpen(false)}
                    aria-label="Fermer le menu"
                    className="flex h-10 w-10 items-center justify-center rounded-[10px] text-[#A0A6B2] hover:bg-white/10 hover:text-white cursor-pointer"
                  >
                    <X className="h-5 w-5" />
                  </button>
                </div>
                <div className="space-y-1">
                  {(
                    [
                      { id: 'home', icon: <Home className="h-4 w-4" /> },
                      { id: 'browser', icon: <Globe className="h-4 w-4" /> },
                      { id: 'automation', icon: <SlidersHorizontal className="h-4 w-4" /> },
                      { id: 'history', icon: <History className="h-4 w-4" /> },
                      { id: 'guide', icon: <BookOpen className="h-4 w-4" /> },
                      { id: 'settings', icon: <Settings className="h-4 w-4" /> },
                      { id: 'about', icon: <Info className="h-4 w-4" /> },
                    ] as Array<{ id: FamsDestination; icon: React.ReactNode }>
                  ).map((entry) => {
                    const active = activeScreen === entry.id;
                    return (
                      <button
                        key={entry.id}
                        type="button"
                        onClick={() => handleSelectScreen(entry.id)}
                        className={`flex min-h-[44px] w-full items-center gap-3 rounded-[12px] px-3 text-sm font-medium cursor-pointer ${
                          active
                            ? 'bg-[#FF6B1A]/18 text-[#FF8F3F]'
                            : 'text-[#F4F5F7] hover:bg-white/[0.07]'
                        }`}
                      >
                        {entry.icon}
                        <span>{DESTINATION_LABELS[entry.id]}</span>
                      </button>
                    );
                  })}
                </div>
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
