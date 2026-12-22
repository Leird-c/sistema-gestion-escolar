import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth.service';

// Control de navegación: la autorización definitiva siempre corresponde al backend.
export const roleGuard: CanActivateFn = route => {
  const auth = inject(AuthService);
  const allowed = route.data['roles'] as readonly string[] | undefined;
  return !allowed || allowed.includes(auth.session()?.rol ?? '')
    ? true : inject(Router).createUrlTree(['/dashboard']);
};
