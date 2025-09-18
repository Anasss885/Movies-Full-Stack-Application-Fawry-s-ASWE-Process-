import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-users-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './users-list.component.html',
  styleUrl: './users-list.component.css'
})
export class UsersListComponent {
  users = [
    { id: 1, username: 'ahmed', password: '123456', role: 'Admin' },
    { id: 2, username: 'sara', password: 'abcdef', role: 'User' },
    { id: 3, username: 'omar', password: 'pass123', role: 'User' }
  ];
}
