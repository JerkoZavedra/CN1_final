import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Alerta } from '../models/alerta.model';

@Injectable({ providedIn: 'root' })
export class AlertaService {
  private readonly baseUrl = `${environment.apiBaseUrl}/alertas`;

  constructor(private http: HttpClient) {}

  listar(): Observable<Alerta[]> {
    return this.http.get<Alerta[]>(this.baseUrl);
  }

  resolver(id: number): Observable<Alerta> {
    return this.http.patch<Alerta>(`${this.baseUrl}/${id}/resolver`, {});
  }
}
