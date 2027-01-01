import React, { useState } from 'react';
import { Check, Copy } from 'lucide-react';
import { COLOR_TOKENS } from '../data/designSystemData';
import type { GlassPreferences } from '../types/famsTypes';
import { BotStatusIndicator, GlassButton, GlassCard } from './GlassPrimitives';

interface DesignSystemShowcaseProps {
  glassPrefs: GlassPreferences;
  onToggleRichGlass: () => void;
  onToggleReduceMotion: () => void;
}

export function DesignSystemShowcase({
  glassPrefs,
  onToggleRichGlass,
  onToggleReduceMotion,
}: DesignSystemShowcaseProps) {
  const [copiedHex, setCopiedHex] = useState<string | null>(null);

  const handleCopy = (hex: string) => {
    navigator.clipboard?.writeText(hex).catch(() => undefined);
    setCopiedHex(hex);
    window.setTimeout(() => setCopiedHex(null), 1600);
  };

  return (
    <div className="space-y-12">
      <div className="max-w-3xl space-y-3">
        <p className="text-sm text-[#FF8F3F]">Étape 2 · Système de design unifié</p>
        <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl [text-wrap:balance]">
          Palette officielle, typographie et verre réaliste
        </h1>
        <p className="text-base leading-relaxed text-[#A0A6B2]">
          Toutes les variables ci-dessous sont centralisées dans{' '}
          <span className="font-mono text-sm text-[#F4F5F7]">FamsColors</span>,{' '}
          <span className="font-mono text-sm text-[#F4F5F7]">FamsTypography</span> et{' '}
          <span className="font-mono text-sm text-[#F4F5F7]">GlassSurface.kt</span>.
        </p>
      </div>

      {/* Palette */}
      <section className="space-y-5">
        <div className="flex flex-wrap items-end justify-between gap-4 border-b border-white/[0.08] pb-3">
          <h2 className="font-display text-xl font-semibold text-white">
            01. Variables de couleurs
          </h2>
          <p className="text-xs text-[#A0A6B2]">Cliquez sur un bloc pour copier le code hexadécimal</p>
        </div>
        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
          {COLOR_TOKENS.map((item) => (
            <button
              key={item.token}
              type="button"
              onClick={() => handleCopy(item.hex)}
              className="group flex items-center gap-4 rounded-[18px] border border-white/10 bg-[#14161B] p-4 text-left hover:border-[#FF8F3F]/45 transition-colors cursor-pointer"
            >
              <div
                className="h-14 w-14 shrink-0 rounded-[12px] border border-white/15"
                style={{ backgroundColor: item.hex }}
              />
              <div className="min-w-0 flex-1">
                <p className="truncate font-display text-sm font-semibold text-white">
                  {item.name}
                </p>
                <p className="mt-0.5 truncate font-mono text-xs text-[#FF8F3F]">
                  {item.hex}
                </p>
                <p className="mt-1 truncate text-xs text-[#A0A6B2]">{item.role}</p>
              </div>
              <span className="text-[#6E7582] group-hover:text-white">
                {copiedHex === item.hex ? (
                  <Check className="h-4 w-4 text-emerald-400" />
                ) : (
                  <Copy className="h-4 w-4" />
                )}
              </span>
            </button>
          ))}
        </div>
      </section>

      {/* Glassmorphism rich vs lite */}
      <section className="space-y-5">
        <div className="flex flex-wrap items-center justify-between gap-4 border-b border-white/[0.08] pb-3">
          <h2 className="font-display text-xl font-semibold text-white">
            02. Surfaces Liquid Glass et repli économique
          </h2>
          <div className="flex items-center gap-2">
            <GlassButton
              type="button"
              variant={glassPrefs.enableRichGlass ? 'primary' : 'secondary'}
              onClick={onToggleRichGlass}
            >
              {glassPrefs.enableRichGlass ? 'Aperçu : Flou réaliste' : 'Aperçu : Mode léger'}
            </GlassButton>
            <GlassButton
              type="button"
              variant="secondary"
              onClick={onToggleReduceMotion}
            >
              {glassPrefs.reduceMotion ? 'Animations réduites' : 'Animations actives'}
            </GlassButton>
          </div>
        </div>

        <div
          className="grid grid-cols-1 gap-6 rounded-[24px] p-6 md:grid-cols-2"
          style={{
            backgroundImage:
              'radial-gradient(circle at 20% 25%, rgba(255,107,26,0.28), transparent 46%), radial-gradient(circle at 82% 75%, rgba(255,143,63,0.18), transparent 42%), linear-gradient(135deg, #101216 0%, #16181F 100%)',
          }}
        >
          <GlassCard richGlass={true} accent className="p-6 space-y-3">
            <p className="text-xs text-[#FF8F3F]">Android 12+ · API 31+</p>
            <h3 className="font-display text-lg font-bold text-white">
              Surface vitrée complète
            </h3>
            <p className="text-sm leading-relaxed text-[#C2C7D0]">
              Gradient multicouche translucide, reflet spéculaire sur le bord supérieur,
              bordure lumineuse orange discrète et ombre portée douce.
            </p>
          </GlassCard>

          <GlassCard richGlass={false} className="p-6 space-y-3">
            <p className="text-xs text-[#A0A6B2]">Repli économie mémoire</p>
            <h3 className="font-display text-lg font-bold text-white">
              Surface optimisée sans flou
            </h3>
            <p className="text-sm leading-relaxed text-[#A0A6B2]">
              Conserve la hiérarchie visuelle, les contrastes AA et les bordures propres
              sur les téléphones Android plus modestes (minSdk 26).
            </p>
          </GlassCard>
        </div>
      </section>

      {/* Buttons & indicators */}
      <section className="grid grid-cols-1 gap-6 lg:grid-cols-2">
        <div className="space-y-4 rounded-[22px] border border-white/10 bg-[#14161B] p-6">
          <h2 className="font-display text-lg font-semibold text-white">
            03. Boutons tactiles (48 dp min.)
          </h2>
          <div className="flex flex-wrap gap-3">
            <GlassButton type="button" reduceMotion={glassPrefs.reduceMotion}>
              Start Bot
            </GlassButton>
            <GlassButton type="button" variant="secondary" reduceMotion={glassPrefs.reduceMotion}>
              Pause
            </GlassButton>
            <GlassButton type="button" variant="danger" reduceMotion={glassPrefs.reduceMotion}>
              Stop Bot
            </GlassButton>
            <GlassButton type="button" disabled>
              Désactivé
            </GlassButton>
          </div>
          <div className="pt-2 flex flex-wrap gap-5 border-t border-white/[0.06]">
            <BotStatusIndicator state="IDLE" reduceMotion={glassPrefs.reduceMotion} />
            <BotStatusIndicator state="RUNNING" reduceMotion={glassPrefs.reduceMotion} />
            <BotStatusIndicator state="WAITING_USER" reduceMotion={glassPrefs.reduceMotion} />
            <BotStatusIndicator state="COMPLETED" reduceMotion={glassPrefs.reduceMotion} />
            <BotStatusIndicator state="FAILED" reduceMotion={glassPrefs.reduceMotion} />
          </div>
        </div>

        <div className="space-y-4 rounded-[22px] border border-white/10 bg-[#14161B] p-6">
          <h2 className="font-display text-lg font-semibold text-white">
            04. Typographie hors-ligne
          </h2>
          <div className="space-y-3">
            <p className="font-display text-[28px] font-bold leading-tight text-white">
              FAMS BOT · Titre principal
            </p>
            <p className="font-display text-lg font-semibold text-[#F4F5F7]">
              Sous-titre de section · Hiérarchie claire
            </p>
            <p className="text-sm leading-relaxed text-[#A0A6B2]">
              Corps de texte naturel en français, optimisé pour la lecture sur écran sombre.
              Dans le projet Android, les fichiers Inter et Roboto sont prévus en ressources locales.
            </p>
            <p className="font-mono text-2xl font-bold text-[#FF8F3F] tabular-nums">
              0 · 12 · 148 · 1 024
            </p>
          </div>
        </div>
      </section>
    </div>
  );
}
