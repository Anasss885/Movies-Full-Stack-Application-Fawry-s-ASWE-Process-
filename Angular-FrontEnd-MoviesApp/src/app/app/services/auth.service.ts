import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private username: string | null = null;
  private password: string | null = null;

  login(username: string, password: string) {
    this.username = username;
    this.password = password;
    // ممكن نخزنهم كمان في localStorage عشان يفضلوا بعد الـ refresh
    localStorage.setItem('username', username);
    localStorage.setItem('password', password);
  }
private isBrowser(): boolean {
  return typeof window !== 'undefined' && typeof localStorage !== 'undefined';
}

getAuthHeader(): string | null {
  if (!this.isBrowser()) return null;

  const token = localStorage.getItem('authToken');
  return token ? `Basic ${token}` : null;
}

isLoggedIn(): boolean {
  if (!this.isBrowser()) return false;

  return !!localStorage.getItem('authToken');
}

getUsername(): string | null {
  if (!this.isBrowser()) return null;

  return localStorage.getItem('username');
}

logout(): void {
  if (this.isBrowser()) {
    localStorage.removeItem('authToken');
    localStorage.removeItem('username');
  }
}
}
