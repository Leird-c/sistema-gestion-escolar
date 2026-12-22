import { Injectable, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, map, tap } from 'rxjs';

export interface LoginResponse {
  token: string;
  id: number;
  nombre: string;
  email: string;
  rol: string;
}

const STORAGE_KEY = 'aula.session';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly router = inject(Router);
  readonly session = signal<LoginResponse | null>(this.restoreSession());

  login(email: string, password: string): Observable<LoginResponse> {
    return this.http.post<LoginResponse>('/api/auth/login', { email, password }).pipe(
      map(response => {
        if (!response || typeof response.token !== 'string' ||
            typeof response.nombre !== 'string' || typeof response.rol !== 'string' ||
            this.isExpired(response.token)) {
          throw new Error('El servidor devolvió una sesión inválida.');
        }
        return response;
      }),
      tap(response => {
        this.session.set(response);
        try { sessionStorage.setItem(STORAGE_KEY, JSON.stringify(response)); }
        catch { /* El acceso sin persistencia sigue siendo válido durante esta vista. */ }
      })
    );
  }

  getToken(): string | null {
    const session = this.session();
    if (!session) return null;
    if (this.isExpired(session.token)) {
      this.clearSession();
      return null;
    }
    return session.token;
  }

  isAuthenticated(): boolean { return this.getToken() !== null; }

  logout(): void {
    this.clearSession();
    void this.router.navigateByUrl('/login');
  }

  private clearSession(): void {
    this.session.set(null);
    try { sessionStorage.removeItem(STORAGE_KEY); } catch { /* Almacenamiento no disponible. */ }
  }

  private restoreSession(): LoginResponse | null {
    try {
      const value = sessionStorage.getItem(STORAGE_KEY);
      if (!value) return null;
      const stored: unknown = JSON.parse(value);
      if (!stored || typeof stored !== 'object') return null;
      const session = stored as Partial<LoginResponse>;
      if (typeof session.token !== 'string' || typeof session.nombre !== 'string' ||
          typeof session.rol !== 'string' || this.isExpired(session.token)) {
        sessionStorage.removeItem(STORAGE_KEY);
        return null;
      }
      return session as LoginResponse;
    } catch { return null; }
  }

  private isExpired(token: string): boolean {
    try {
      const segment = token.split('.')[1];
      if (!segment) return true;
      const claims: unknown = JSON.parse(atob(segment.replace(/-/g, '+').replace(/_/g, '/')));
      if (!claims || typeof claims !== 'object') return true;
      const exp = (claims as { exp?: unknown }).exp;
      return typeof exp !== 'number' || exp * 1000 <= Date.now();
    } catch { return true; }
  }
}
