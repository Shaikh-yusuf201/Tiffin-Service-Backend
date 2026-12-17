
import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterLink, FormsModule, CommonModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {

  email = '';
  password = '';
  errorMessage = '';
  showPassword = false;

  
  constructor(
    private authService: AuthService,
    private router: Router
  ) {}



  togglePasswordVisibility(): void {
  this.showPassword = !this.showPassword;
}

  onLogin(): void {

    this.errorMessage = '';

    this.authService.login({
      email: this.email,
      password: this.password
    }).subscribe({

      next: (response) => {

        console.log('Login successful');

        const role = this.authService.getRole();

        if (role === 'ADMIN') {
          this.router.navigate(['/admin/dashboard']);
        }
        else if (role === 'CUSTOMER') {
          this.router.navigate(['/customer/dashboard']);
        }
        else {
          this.errorMessage = 'Invalid user role.';
          this.authService.logout();
        }
      },

      error: (error) => {
        console.error('Login failed:', error);
        this.errorMessage = 'Invalid email or password.';
      }
    });
  }
}
