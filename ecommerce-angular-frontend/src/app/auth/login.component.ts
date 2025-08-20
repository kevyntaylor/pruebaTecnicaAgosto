import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../shared/auth.service';

@Component({
  standalone: true,
  selector: 'app-login',
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  email = 'admin@example.com';
  password = 'admin123';
  loading = false;
  error = '';

  constructor(private auth: AuthService, private router: Router) {}

  onSubmit() {
    this.loading = true;
    this.error = '';
    this.auth.login(this.email, this.password).subscribe({
      next: (r) => { this.auth.setToken(r.token); this.router.navigateByUrl('/dashboard'); },
      error: () => { this.error = 'Credenciales inválidas o servidor no disponible.'; this.loading = false; }
    });
  }

  seed() {
    this.auth.register(this.email,this.password,'USER').subscribe({
      next: () => alert('Usuario demo creado. Ahora inicia sesión.'),
      error: () => alert('Quizás ya existe. Intenta iniciar sesión.')
    });
  }
}
