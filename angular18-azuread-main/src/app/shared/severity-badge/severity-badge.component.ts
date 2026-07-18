import { CommonModule } from '@angular/common';
import { Component, Input } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';

export type NivelBadge = 'verde' | 'amarillo' | 'rojo';

@Component({
  selector: 'app-severity-badge',
  standalone: true,
  imports: [CommonModule, MatIconModule],
  template: `
    <span class="badge" [ngClass]="nivel">
      <mat-icon>{{ icono }}</mat-icon>
      {{ etiqueta }}
    </span>
  `,
  styles: [`
    .badge {
      display: inline-flex;
      align-items: center;
      gap: 4px;
      padding: 2px 10px;
      border-radius: 999px;
      font-size: 12.5px;
      font-weight: 600;
      line-height: 22px;
      white-space: nowrap;
    }
    .badge mat-icon {
      font-size: 16px;
      width: 16px;
      height: 16px;
    }
    .verde { background: var(--color-verde-bg); color: var(--color-verde); }
    .amarillo { background: var(--color-amarillo-bg); color: var(--color-amarillo-dark); }
    .rojo { background: var(--color-rojo-bg); color: var(--color-rojo); }
  `],
})
export class SeverityBadgeComponent {
  @Input() nivel: NivelBadge = 'verde';
  @Input() etiqueta = '';

  get icono(): string {
    switch (this.nivel) {
      case 'rojo':
        return 'error';
      case 'amarillo':
        return 'warning';
      default:
        return 'check_circle';
    }
  }
}
