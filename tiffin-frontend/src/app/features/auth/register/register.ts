import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService, RegisterRequest } from '../../../core/services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, RouterLink, FormsModule],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class Register {

  name = '';
  email = '';
  phone = '';
  password = '';
  showPassword = false;



  errorMessage = '';
  successMessage = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onRegister(): void {

    this.errorMessage = '';
    this.successMessage = '';

    const request: RegisterRequest = {
      name: this.name,
      email: this.email,
      phone: this.phone,
      password: this.password
    };

    this.authService.register(request).subscribe({

      next: (response) => {
        this.successMessage = 'Account created successfully!';

        console.log('Registration successful:', response);

        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 1500);
      },

      error: (error) => {
        console.error('Registration failed:', error);

        this.errorMessage =
          error.error?.message || 'Registration failed. Please try again.';
      }

    });
  }

  togglePasswordVisibility(): void {
  this.showPassword = !this.showPassword;
}
}