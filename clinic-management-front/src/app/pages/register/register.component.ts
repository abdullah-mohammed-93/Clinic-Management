import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({ selector: 'app-register', templateUrl: './register.component.html', styleUrls: ['./register.component.css'] })
export class RegisterComponent {
  name = '';
  email = '';
  password = '';
  confirmPassword = '';
  error = '';
  loading = false;

  constructor(private auth: AuthService, private router: Router) {}

  submit(): void {
    this.error = '';
    if (!this.name.trim() || !this.email.trim() || !this.password) { this.error = 'Complete all required fields.'; return; }
    if (this.password.length < 6) { this.error = 'Password must contain at least 6 characters.'; return; }
    if (this.password !== this.confirmPassword) { this.error = 'Passwords do not match.'; return; }
    this.loading = true;
    this.auth.register({ name: this.name, email: this.email, password: this.password }).subscribe({
      next: () => { this.loading = false; this.router.navigate(['/']); },
      error: err => { this.loading = false; this.error = err.status === 400 ? 'This email is already registered or the data is invalid.' : 'Could not connect to the server.'; }
    });
  }
}
