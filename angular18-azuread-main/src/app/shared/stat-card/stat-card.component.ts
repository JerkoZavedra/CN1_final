import { CommonModule } from '@angular/common';
import { Component, Input } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';

export type VarianteStatCard = 'neutral' | 'verde' | 'amarillo' | 'rojo';

@Component({
  selector: 'app-stat-card',
  standalone: true,
  imports: [CommonModule, MatIconModule],
  template: `
    <div class="stat-card" [ngClass]="variante">
      <div class="icono">
        <mat-icon>{{ icono }}</mat-icon>
      </div>
      <div class="contenido">
        <span class="valor">{{ valor }}</span>
        <span class="titulo">{{ titulo }}</span>
      </div>
    </div>
  `,
  styles: [`
    .stat-card {
      display: flex;
      align-items: center;
      gap: 14px;
      padding: 18px 20px;
      border-radius: 12px;
      background: var(--color-superficie);
      box-shadow: 0 1px 3px rgba(0,0,0,.08);
      border-left: 4px solid var(--color-petrol);
    }
    .icono {
      width: 44px;
      height: 44px;
      border-radius: 10px;
      display: flex;
      align-items: center;
      justify-content: center;
      background: var(--color-petrol-bg);
      color: var(--color-petrol);
      flex-shrink: 0;
    }
    .contenido {
      display: flex;
      flex-direction: column;
    }
    .valor {
      font-size: 26px;
      font-weight: 700;
      line-height: 1.1;
      color: var(--color-texto);
    }
    .titulo {
      font-size: 13px;
      color: var(--color-texto-secundario);
      margin-top: 2px;
    }
    .stat-card.verde { border-left-color: var(--color-verde); }
    .stat-card.verde .icono { background: var(--color-verde-bg); color: var(--color-verde); }
    .stat-card.amarillo { border-left-color: var(--color-amarillo-dark); }
    .stat-card.amarillo .icono { background: var(--color-amarillo-bg); color: var(--color-amarillo-dark); }
    .stat-card.rojo { border-left-color: var(--color-rojo); }
    .stat-card.rojo .icono { background: var(--color-rojo-bg); color: var(--color-rojo); }
  `],
})
export class StatCardComponent {
  @Input() titulo = '';
  @Input() valor: string | number = '';
  @Input() icono = 'insights';
  @Input() variante: VarianteStatCard = 'neutral';
}
