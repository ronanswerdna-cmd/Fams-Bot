import React, { useState } from 'react';
import { Bot } from 'lucide-react';
import type { SchedulerState } from '../types/famsTypes';
import { SCHEDULER_LABELS } from '../types/famsTypes';

interface GlassCardProps {
  children: React.ReactNode;
  richGlass: boolean;
  accent?: boolean;
  className?: string;
}

export function GlassCard({
  children,
  richGlass,
  accent = false,
  className = '',
}: GlassCardProps) {
  const surfaceClass = richGlass
    ? accent
      ? 'fams-glass-accent'
      : 'fams-glass'
    : accent
      ? 'fams-glass-lite-accent'
      : 'fams-glass-lite';

  return (
    <div className={`rounded-[22px] ${surfaceClass} ${className}`}>
      {children}
    </div>
  );
}

interface GlassButtonProps extends React.ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: 'primary' | 'secondary' | 'danger';
  fullWidth?: boolean;
  reduceMotion?: boolean;
}

export function GlassButton({
  children,
  variant = 'primary',
  fullWidth = false,
  reduceMotion = false,
  className = '',
  ...props
}: GlassButtonProps) {
  const variantClass =
    variant === 'primary'
      ? 'fams-btn-primary'
      : variant === 'danger'
        ? 'fams-btn-danger'
        : 'fams-btn-secondary';

  return (
    <button
      {...props}
      className={[
        'inline-flex min-h-[44px] items-center justify-center gap-2 rounded-[14px] px-4 py-2.5 text-sm font-semibold whitespace-nowrap shrink-0 cursor-pointer focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-[#FF8F3F] focus-visible:ring-offset-2 focus-visible:ring-offset-[#0E0F12] disabled:opacity-45 disabled:cursor-not-allowed',
        reduceMotion ? '' : 'transition-transform duration-150 ease-out active:scale-[0.97]',
        fullWidth ? 'w-full' : '',
        variantClass,
        className,
      ].join(' ')}
    >
      {children}
    </button>
  );
}

interface BotStatusIndicatorProps {
  state: SchedulerState;
  reduceMotion: boolean;
}

export function BotStatusIndicator({ state, reduceMotion }: BotStatusIndicatorProps) {
  const isActive =
    state === 'SCANNING' ||
    state === 'DETECTING' ||
    state === 'ANALYZING' ||
    state === 'RUNNING' ||
    state === 'CAPTURING';

  const colorClass =
    state === 'COMPLETED'
      ? 'text-emerald-400'
      : state === 'FAILED'
        ? 'text-red-400'
        : state === 'WAITING_USER' || state === 'PAUSED'
          ? 'text-amber-300'
          : state === 'IDLE'
            ? 'text-[#A0A6B2]'
            : 'text-[#FF8F3F]';

  const dotColor =
    state === 'COMPLETED'
      ? '#34D399'
      : state === 'FAILED'
        ? '#F87171'
        : state === 'WAITING_USER' || state === 'PAUSED'
          ? '#FBBF24'
          : state === 'IDLE'
            ? '#6E7582'
            : '#FF8F3F';

  return (
    <div className={`inline-flex items-center gap-2 text-sm font-medium ${colorClass}`}>
      <span className="relative inline-flex h-3.5 w-3.5 items-center justify-center">
        {isActive && !reduceMotion && (
          <span
            className="absolute inset-0 rounded-full border border-current opacity-50"
            style={{ animation: 'ping 1.4s cubic-bezier(0, 0, 0.2, 1) infinite' }}
          />
        )}
        <span
          className="h-2 w-2 rounded-full"
          style={{ backgroundColor: dotColor }}
        />
      </span>
      <span>{SCHEDULER_LABELS[state]}</span>
    </div>
  );
}

interface LogoImageProps {
  src: string;
  alt: string;
  className?: string;
}

export function LogoImage({ src, alt, className = '' }: LogoImageProps) {
  const [failed, setFailed] = useState(false);

  if (failed) {
    return (
      <div
        className={`flex flex-col items-center justify-center bg-gradient-to-br from-[#231914] via-[#17191F] to-[#111216] text-[#FF8F3F] border border-[#FF8F3F]/30 ${className}`}
        role="img"
        aria-label={alt}
      >
        <Bot className="h-1/3 w-1/3" strokeWidth={1.75} />
        <span className="mt-1 text-[11px] font-bold tracking-wider text-white">FAMS BOT</span>
      </div>
    );
  }

  return (
    <img
      src={src}
      alt={alt}
      referrerPolicy="no-referrer"
      onError={() => setFailed(true)}
      className={`object-cover ${className}`}
    />
  );
}
