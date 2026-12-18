import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ClinicApiService {
  private readonly baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getAll(resource: string): Observable<any[]> { return this.http.get<any[]>(`${this.baseUrl}/${resource}`); }
  getOne(resource: string, id: number): Observable<any> { return this.http.get<any>(`${this.baseUrl}/${resource}/${id}`); }
  create(resource: string, data: any): Observable<any> { return this.http.post<any>(`${this.baseUrl}/${resource}`, data); }
  update(resource: string, id: number, data: any): Observable<any> { return this.http.put<any>(`${this.baseUrl}/${resource}/${id}`, data); }
  delete(resource: string, id: number): Observable<void> { return this.http.delete<void>(`${this.baseUrl}/${resource}/${id}`); }
  cancelAppointment(id: number): Observable<any> { return this.http.patch<any>(`${this.baseUrl}/appointments/${id}/cancel`, {}); }
}
