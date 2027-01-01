import React from 'react';
import { FAMS_ASSETS } from '../data/designSystemData';
import { GlassCard, LogoImage } from './GlassPrimitives';

interface IdentityShowcaseProps {
  richGlass: boolean;
}

export function IdentityShowcase({ richGlass }: IdentityShowcaseProps) {
  return (
    <div className="space-y-12">
      <div className="max-w-3xl space-y-3">
        <p className="text-sm text-[#FF8F3F]">Identité visuelle officielle · Option 3 validée</p>
        <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl [text-wrap:balance]">
          Déclinaison orange, blanc et noir charbon
        </h1>
        <p className="text-base leading-relaxed text-[#A0A6B2]">
          Le robot, la couronne, le casque, l’emblème F et la signature ont été conservés
          fidèlement. Le logo original bleu/violet reste intact dans le projet.
        </p>
      </div>

      <div className="grid grid-cols-1 gap-6 md:grid-cols-2">
        <GlassCard richGlass={richGlass} accent className="p-6 space-y-4">
          <div className="flex items-baseline justify-between">
            <h2 className="font-display text-lg font-bold text-white">
              Logo principal harmonisé
            </h2>
            <span className="text-xs text-[#FF8F3F]">Officiel v1.0</span>
          </div>
          <LogoImage
            src={FAMS_ASSETS.orangeLogo}
            alt="Logo principal FAMS BOT orange, blanc et noir charbon"
            className="aspect-square w-full rounded-[18px]"
          />
          <p className="text-xs leading-relaxed text-[#A0A6B2]">
            Utilisé sur l’écran d’accueil, l’écran de démarrage et la page À propos.
          </p>
        </GlassCard>

        <GlassCard richGlass={richGlass} className="p-6 space-y-4">
          <div className="flex items-baseline justify-between">
            <h2 className="font-display text-lg font-bold text-white">
              Logo original préservé
            </h2>
            <span className="text-xs text-[#A0A6B2]">Archive intacte</span>
          </div>
          <LogoImage
            src={FAMS_ASSETS.originalLogo}
            alt="Logo original FAMS BOT bleu et violet préservé"
            className="aspect-square w-full rounded-[18px]"
          />
          <p className="text-xs leading-relaxed text-[#A0A6B2]">
            Conservé sans modification dans{' '}
            <span className="font-mono text-[#F4F5F7]">
              android/ui/src/main/res/drawable/fams_bot_logo_original_backup.png
            </span>.
          </p>
        </GlassCard>
      </div>

      <div className="grid grid-cols-1 gap-6 md:grid-cols-3">
        <GlassCard richGlass={richGlass} className="p-6 space-y-4">
          <h3 className="font-display text-base font-semibold text-white">
            Icône Android carrée
          </h3>
          <div className="flex justify-center rounded-[18px] bg-[#121316] p-6">
            <LogoImage
              src={FAMS_ASSETS.launcherIcon}
              alt="Icône Android carrée FAMS BOT"
              className="h-32 w-32 rounded-[26px] shadow-[0_14px_30px_-10px_rgba(255,107,26,0.4)]"
            />
          </div>
          <p className="text-xs text-[#A0A6B2]">
            Marges de sécurité adaptées aux masques cercle, squircle et carré Android.
          </p>
        </GlassCard>

        <GlassCard richGlass={richGlass} className="p-6 space-y-4">
          <h3 className="font-display text-base font-semibold text-white">
            Icône monochrome (Android 13+)
          </h3>
          <div className="flex justify-center rounded-[18px] bg-[#121316] p-6">
            <div className="flex h-32 w-32 items-center justify-center rounded-[26px] border border-white/10 bg-[#1B1E26]">
              <svg
                viewBox="0 0 108 108"
                className="h-24 w-24"
                role="img"
                aria-label="Aperçu icône monochrome FAMS BOT"
              >
                <path fill="#FFFFFF" d="M41,30 L45,22 L54,27 L63,22 L67,30 L67,34 L41,34 Z" />
                <path
                  fill="#FFFFFF"
                  d="M34,42 C34,36.5 38.5,32 44,32 L64,32 C69.5,32 74,36.5 74,42 L74,60 C74,65.5 69.5,70 64,70 L44,70 C38.5,70 34,65.5 34,60 Z M41,45 L41,57 C41,60.3 43.7,63 47,63 L61,63 C64.3,63 67,60.3 67,57 L67,45 C67,41.7 64.3,39 61,39 L47,39 C43.7,39 41,41.7 41,45 Z"
                />
                <path
                  fill="none"
                  stroke="#FFFFFF"
                  strokeWidth="3.2"
                  strokeLinecap="round"
                  d="M44,51 C44,48 49,48 51,51 M57,51 C59,48 64,48 64,51"
                />
                <path fill="#FFFFFF" d="M29,46 L33,46 L33,57 L29,57 C27.3,57 26,55.7 26,54 L26,49 C26,47.3 27.3,46 29,46 Z" />
                <path fill="#FFFFFF" d="M75,46 L79,46 C80.7,46 82,47.3 82,49 L82,54 C82,55.7 80.7,57 79,57 L75,57 Z" />
                <path fill="#FFFFFF" d="M48,74 L62,74 L60,78 L52,78 L51,81 L59,81 L57.5,84 L50.5,84 L48,88 L44,88 Z" />
              </svg>
            </div>
          </div>
          <p className="text-xs text-[#A0A6B2]">
            Vector drawable généré :{' '}
            <span className="font-mono text-[#F4F5F7]">ic_fams_bot_monochrome.xml</span>.
          </p>
        </GlassCard>

        <GlassCard richGlass={richGlass} className="p-6 flex flex-col justify-between space-y-4">
          <div className="space-y-2">
            <h3 className="font-display text-base font-semibold text-white">
              Signature officielle
            </h3>
            <p className="text-xs leading-relaxed text-[#A0A6B2]">
              Affichée discrètement sur l’écran d’accueil et dans la section À propos,
              sans surcharger le tableau de bord.
            </p>
          </div>
          <div className="rounded-[14px] bg-black/35 p-4 text-center">
            <p className="font-display text-sm font-bold text-white">FAMS BOT · v1.0.0</p>
            <p className="mt-1 text-xs font-medium text-[#FF8F3F]">
              Designed &amp; Developed by CRYPTO MG
            </p>
          </div>
        </GlassCard>
      </div>
    </div>
  );
}
