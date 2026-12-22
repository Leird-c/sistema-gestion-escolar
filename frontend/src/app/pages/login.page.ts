import { HttpErrorResponse } from '@angular/common/http';
import { Component, DestroyRef, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { finalize } from 'rxjs';
import { AuthService } from '../core/auth.service';

@Component({
  selector: 'app-login-page',
  imports: [ReactiveFormsModule],
  templateUrl: './login.page.html',
  styleUrl: './login.page.css'
})
export class LoginPage {
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);
  private readonly destroyRef = inject(DestroyRef);

  readonly form = new FormGroup({
    email: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.email] }),
    password: new FormControl('', { nonNullable: true, validators: [Validators.required] })
  });
  readonly submitted = signal(false);
  readonly showPassword = signal(false);
  readonly busy = signal(false);
  readonly errorMessage = signal('');
  readonly year = new Date().getFullYear();

  hasError(field: 'email' | 'password'): boolean {
    const control = this.form.controls[field];
    return control.invalid && (control.touched || this.submitted());
  }

  togglePassword(): void { this.showPassword.update(value => !value); }

  onSubmit(): void {
    if (this.busy()) return;
    this.submitted.set(true);
    this.form.markAllAsTouched();
    this.errorMessage.set('');
    if (this.form.invalid) return;

    this.busy.set(true);
    const { email, password } = this.form.getRawValue();
    this.auth.login(email.trim(), password).pipe(
      takeUntilDestroyed(this.destroyRef),
      finalize(() => this.busy.set(false))
    ).subscribe({
      next: () => {
        this.form.controls.password.reset();
        void this.router.navigateByUrl(this.safeReturnUrl());
      },
      error: (error: unknown) => {
        if (error instanceof HttpErrorResponse) {
          if (error.status === 0) {
            this.errorMessage.set('No se pudo conectar con Spring Boot. Verifica que el backend esté encendido en el puerto 8080.');
          } else if (error.status === 400 || error.status === 401) {
            this.errorMessage.set('Correo o contraseña incorrectos.');
          } else {
            this.errorMessage.set('No se pudo iniciar sesión. Inténtalo nuevamente.');
          }
        } else {
          this.errorMessage.set('No fue posible validar la sesión recibida.');
        }
      }
    });
  }

  private safeReturnUrl(): string {
    const value = this.route.snapshot.queryParamMap.get('returnUrl');
    return value && value.startsWith('/') && !value.startsWith('//') && !value.startsWith('/\\') &&
      !value.startsWith('/login') ? value : '/dashboard';
  }
}
