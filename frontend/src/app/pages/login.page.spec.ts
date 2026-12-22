import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { NEVER } from 'rxjs';
import { AuthService } from '../core/auth.service';
import { LoginPage } from './login.page';

describe('LoginPage', () => {
  let sent: { email: string; password: string } | null;
  beforeEach(async () => {
    sent = null;
    await TestBed.configureTestingModule({
      imports: [LoginPage],
      providers: [
        provideRouter([]),
        { provide: AuthService, useValue: {
          login: (email: string, password: string) => {
            sent = { email, password };
            return NEVER;
          }
        } }
      ]
    }).compileComponents();
  });

  it('should display the form fields', () => {
    const fixture = TestBed.createComponent(LoginPage);
    fixture.detectChanges();
    const el = fixture.nativeElement as HTMLElement;
    expect(el.querySelector('#login-email')).toBeTruthy();
    expect(el.querySelector('#login-password')).toBeTruthy();
  });

  it('should not send invalid data', () => {
    const fixture = TestBed.createComponent(LoginPage);
    const component = fixture.componentInstance;
    component.form.controls.email.setValue('no-es-email');
    component.form.controls.password.setValue('');
    component.onSubmit();
    expect(component.form.invalid).toBe(true);
    expect(sent).toBeNull();
  });

  it('should submit valid credentials to AuthService', () => {
    const fixture = TestBed.createComponent(LoginPage);
    const component = fixture.componentInstance;
    component.form.controls.email.setValue(' docente@ejemplo.edu.pe ');
    component.form.controls.password.setValue('clave-segura');
    component.onSubmit();
    expect(sent).toEqual({ email: 'docente@ejemplo.edu.pe', password: 'clave-segura' });
    expect(component.busy()).toBe(true);
  });
});
