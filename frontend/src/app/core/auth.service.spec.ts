import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';
import { AuthService, LoginResponse } from './auth.service';

describe('AuthService', () => {
  let auth: AuthService;
  let http: HttpTestingController;

  beforeEach(() => {
    sessionStorage.clear();
    TestBed.configureTestingModule({
      providers: [provideRouter([]), provideHttpClient(), provideHttpClientTesting()]
    });
    auth = TestBed.inject(AuthService);
    http = TestBed.inject(HttpTestingController);
  });
  afterEach(() => { http.verify(); sessionStorage.clear(); });

  it('should use the real login endpoint and retain the received JWT', () => {
    const payload = btoa(JSON.stringify({ exp: Math.floor(Date.now() / 1000) + 3600 }));
    const response: LoginResponse = {
      token: `header.${payload}.signature`, id: 1, nombre: 'Docente Ejemplo',
      email: 'docente@ejemplo.edu.pe', rol: 'DOCENTE'
    };
    auth.login(response.email, 'clave123').subscribe();
    const request = http.expectOne('/api/auth/login');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual({ email: response.email, password: 'clave123' });
    request.flush(response);
    expect(auth.isAuthenticated()).toBe(true);
    expect(auth.session()?.rol).toBe('DOCENTE');
    expect(sessionStorage.getItem('aula.session')).toContain('Docente Ejemplo');
    expect(sessionStorage.getItem('aula.session')).not.toContain('clave123');
  });
});
