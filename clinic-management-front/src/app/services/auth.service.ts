import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

export interface ClinicUser {
  id: number;
  name: string;
  email: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly apiUrl = 'http://localhost:8080/api/users';
  private readonly storageKey = 'clinicUser';

  constructor(private http: HttpClient) {}

  register(data: { name: string; email: string; password: string }): Observable<ClinicUser> {
    return this.http.post<ClinicUser>(`${this.apiUrl}/register`, data).pipe(
      tap(user => this.saveUser(user))
    );
  }

  login(data: { email: string; password: string }): Observable<ClinicUser> {
    return this.http.post<ClinicUser>(`${this.apiUrl}/login`, data).pipe(
      tap(user => this.saveUser(user))
    );
  }

  saveUser(user: ClinicUser): void {
    localStorage.setItem(this.storageKey, JSON.stringify(user));
  }

  getUser(): ClinicUser | null {
    const value = localStorage.getItem(this.storageKey);
    if (!value) return null;
    try {
      return JSON.parse(value) as ClinicUser;
    } catch {
      localStorage.removeItem(this.storageKey);
      return null;
    }
  }

  getUserId(): number | null {
    return this.getUser()?.id ?? null;
  }

  isLoggedIn(): boolean {
    return this.getUserId() !== null;
  }

  logout(): void {
    localStorage.removeItem(this.storageKey);
  }
}
