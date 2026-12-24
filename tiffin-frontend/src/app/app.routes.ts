import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth-guard';
import { roleGuard } from './core/guards/role-guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },

  {
    path: 'login',
    loadComponent: () =>
      import('./features/auth/login/login')
        .then(m => m.Login)
  },

  {
    path: 'register',
    loadComponent: () =>
      import('./features/auth/register/register')
        .then(m => m.Register)
  },

  {
    path: 'admin/dashboard',
    canActivate: [authGuard, roleGuard],
    data: { expectedRole: 'ADMIN' },
    loadComponent: () =>
      import('./features/admin/dashboard/dashboard')
        .then(m => m.Dashboard)
  },

  {
    path: 'admin/menu-management',
    canActivate: [authGuard, roleGuard],
    data: { expectedRole: 'ADMIN' },
    loadComponent: () =>
      import('./features/admin/menu-management/menu-management')
        .then(m => m.MenuManagement)
  },

  {
    path: 'customer/dashboard',
    canActivate: [authGuard, roleGuard],
    data: { expectedRole: 'CUSTOMER' },
    loadComponent: () =>
      import('./features/customer/dashboard/dashboard')
        .then(m => m.Dashboard)
  },

  {
    path: 'customer/menu',
    canActivate: [authGuard, roleGuard],
    data: { expectedRole: 'CUSTOMER' },
    loadComponent: () =>
      import('./features/customer/dashboard/menu/Customer-Menu')
        .then(m => m.CustomerMenuComponent)
  },

  { path: '**', redirectTo: 'login' }
];