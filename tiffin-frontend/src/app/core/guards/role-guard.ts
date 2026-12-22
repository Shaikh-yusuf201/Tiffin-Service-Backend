import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

export const roleGuard: CanActivateFn = (route, state) => {

  const authService = inject(AuthService);
  const router = inject(Router);

  const expectedRole = route.data['expectedRole'];
  const actualRole = authService.getRole();

  if (!authService.isLoggedIn()) {
    return router.createUrlTree(['/login']);
  }

  if (actualRole === expectedRole) {
    return true;
  }

  if (actualRole === 'ADMIN') {
    return router.createUrlTree(['/admin/dashboard']);
  }

  if (actualRole === 'CUSTOMER') {
    return router.createUrlTree(['/customer/dashboard']);
  }

  return router.createUrlTree(['/login']);
};