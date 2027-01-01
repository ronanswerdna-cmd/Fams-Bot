import React, { useState } from 'react';
import { Check, Copy, FileCode2 } from 'lucide-react';
import { GENERATED_CODE_FILES } from '../data/designSystemData';
import { GlassButton, GlassCard } from './GlassPrimitives';

interface KotlinCodeExplorerProps {
  richGlass: boolean;
}

export function KotlinCodeExplorer({ richGlass }: KotlinCodeExplorerProps) {
  const [selectedId, setSelectedId] = useState<string>(GENERATED_CODE_FILES[0].id);
  const [copied, setCopied] = useState(false);

  const selectedFile =
    GENERATED_CODE_FILES.find((f) => f.id === selectedId) ?? GENERATED_CODE_FILES[0];

  const handleCopy = () => {
    navigator.clipboard?.writeText(selectedFile.content).catch(() => undefined);
    setCopied(true);
    window.setTimeout(() => setCopied(false), 1600);
  };

  return (
    <div className="space-y-8">
      <div className="max-w-3xl space-y-3">
        <p className="text-sm text-[#FF8F3F]">Sources Android générées · Prêtes pour VS Code &amp; GitHub</p>
        <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl [text-wrap:balance]">
          Fichiers Kotlin, Compose et Gradle
        </h1>
        <p className="text-base leading-relaxed text-[#A0A6B2]">
          Visualisation directe des vrais fichiers créés dans le dossier{' '}
          <span className="font-mono text-sm text-[#F4F5F7]">android/</span> (module{' '}
          <span className="font-mono text-sm text-[#F4F5F7]">:ui</span>,{' '}
          <span className="font-mono text-sm text-[#F4F5F7]">:domain</span> et configuration
          Gradle).
        </p>
      </div>

      <div className="grid grid-cols-1 gap-6 lg:grid-cols-[290px_1fr]">
        <GlassCard richGlass={richGlass} className="fams-scroll max-h-[640px] overflow-y-auto p-3">
          <p className="px-3 py-2 text-xs font-medium text-[#A0A6B2]">
            {GENERATED_CODE_FILES.length} fichiers inspectables
          </p>
          <div className="space-y-1">
            {GENERATED_CODE_FILES.map((file) => {
              const active = file.id === selectedFile.id;
              return (
                <button
                  key={file.id}
                  type="button"
                  onClick={() => {
                    setSelectedId(file.id);
                    setCopied(false);
                  }}
                  className={`flex min-h-[42px] w-full items-center justify-between gap-2 rounded-[12px] px-3 py-2 text-left text-xs cursor-pointer transition-colors ${
                    active
                      ? 'bg-[#FF6B1A]/18 text-[#FF8F3F] font-semibold'
                      : 'text-[#C2C7D0] hover:bg-white/[0.06] hover:text-white'
                  }`}
                >
                  <span className="flex min-w-0 items-center gap-2">
                    <FileCode2 className="h-3.5 w-3.5 shrink-0" />
                    <span className="truncate">{file.label}</span>
                  </span>
                  <span className="shrink-0 font-mono text-[10px] text-[#6E7582]">
                    {file.module}
                  </span>
                </button>
              );
            })}
          </div>
        </GlassCard>

        <GlassCard richGlass={richGlass} className="flex min-w-0 flex-col overflow-hidden">
          <div className="flex flex-wrap items-center justify-between gap-3 border-b border-white/[0.08] px-5 py-3.5">
            <div className="min-w-0">
              <p className="truncate font-display text-sm font-semibold text-white">
                {selectedFile.label}
              </p>
              <p className="truncate font-mono text-[11px] text-[#A0A6B2]">
                {selectedFile.path}
              </p>
            </div>
            <GlassButton type="button" variant="secondary" onClick={handleCopy}>
              {copied ? <Check className="h-4 w-4 text-emerald-400" /> : <Copy className="h-4 w-4" />}
              <span>{copied ? 'Copié' : 'Copier'}</span>
            </GlassButton>
          </div>
          <pre className="fams-scroll max-h-[560px] overflow-auto bg-black/35 p-5 font-mono text-[12px] leading-relaxed text-[#E5E7EB]">
            <code>{selectedFile.content}</code>
          </pre>
        </GlassCard>
      </div>
    </div>
  );
}
