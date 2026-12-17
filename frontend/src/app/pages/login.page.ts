import { Component, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-login-page',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './login.page.html',
  styleUrl: './login.page.css'
})
export class LoginPage {
  readonly form = new FormGroup({
    email: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.email] }),
    password: new FormControl('', { nonNullable: true, validators: [Validators.required] })
  });
  readonly submitted = signal(false);
  readonly showPassword = signal(false);
  readonly previewFeedback = signal(false);
  readonly year = new Date().getFullYear();

  hasError(field: 'email' | 'password'): boolean {
    const control = this.form.controls[field];
    return control.invalid && (control.touched || this.submitted());
  }

  togglePassword(): void {
    this.showPassword.update(value => !value);
  }

  onSubmit(): void {
    this.submitted.set(true);
    this.form.markAllAsTouched();
    this.previewFeedback.set(false);

    if (this.form.invalid) return;
    // Este commit valida el formulario localmente. No se envían credenciales
    // ni se simula una sesión; la API JWT se integrará en el próximo avance.
    this.previewFeedback.set(true);
  }
}
