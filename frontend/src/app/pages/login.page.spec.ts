import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { LoginPage } from './login.page';

describe('LoginPage', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LoginPage],
      providers: [provideRouter([])]
    }).compileComponents();
  });

  it('should display the email and password fields', () => {
    const fixture = TestBed.createComponent(LoginPage);
    fixture.detectChanges();
    const element = fixture.nativeElement as HTMLElement;
    expect(element.querySelector('#login-email')).toBeTruthy();
    expect(element.querySelector('#login-password')).toBeTruthy();
  });

  it('should reject invalid form data', () => {
    const fixture = TestBed.createComponent(LoginPage);
    const component = fixture.componentInstance;
    component.form.controls.email.setValue('correo-invalido');
    component.form.controls.password.setValue('');
    component.onSubmit();
    expect(component.form.invalid).toBe(true);
    expect(component.previewFeedback()).toBe(false);
  });

  it('should display preview feedback without authenticating', () => {
    const fixture = TestBed.createComponent(LoginPage);
    const component = fixture.componentInstance;
    component.form.controls.email.setValue('docente@ejemplo.edu.pe');
    component.form.controls.password.setValue('test1234');
    component.onSubmit();
    expect(component.form.valid).toBe(true);
    expect(component.previewFeedback()).toBe(true);
  });
});
