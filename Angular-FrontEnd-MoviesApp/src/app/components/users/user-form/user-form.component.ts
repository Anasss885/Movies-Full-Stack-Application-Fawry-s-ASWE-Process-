import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-user-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './user-form.component.html',
  styleUrl: './user-form.component.css'
})
export class UserFormComponent {
  user = {
    id: 0,
    username: '',
    password: '',
    role: 'User'
  };

  onSubmit() {
    console.log('User submitted:', this.user);
    alert(`User Submitted:
ID: ${this.user.id}
Username: ${this.user.username}
Password: ${this.user.password}
Role: ${this.user.role}`);
  }
}
