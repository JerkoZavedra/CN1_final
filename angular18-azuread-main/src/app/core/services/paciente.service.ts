import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Paciente, PacienteDetalle } from '../models/paciente.model';

@Injectable({ providedIn: 'root' })
export class PacienteService {
  private readonly baseUrl = `${environment.apiBaseUrl}/pacientes`;

  constructor(private http: HttpClient) {}

  listar(): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(this.baseUrl);
  }

  detalle(id: number): Observable<PacienteDetalle> {
    return this.http.get<PacienteDetalle>(`${this.baseUrl}/${id}`);
  }
}
