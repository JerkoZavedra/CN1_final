import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { SimulacionRequest, SimulacionResponse } from '../models/simulacion.model';

@Injectable({ providedIn: 'root' })
export class SimulacionService {
  private readonly baseUrl = `${environment.apiBaseUrl}/simulacion`;

  constructor(private http: HttpClient) {}

  simular(request: SimulacionRequest): Observable<SimulacionResponse> {
    return this.http.post<SimulacionResponse>(this.baseUrl, request);
  }
}
