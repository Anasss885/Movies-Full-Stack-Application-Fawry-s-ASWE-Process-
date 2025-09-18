import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home.component';
import { LoginComponent } from './components/login/login.component';
import { MoviesListComponent } from './components/movies/movies-list/movies-list.component';
import { MovieFormComponent } from './components/movies/movie-form/movie-form.component';
import { UsersListComponent } from './components/users/users-list/users-list.component';
import { UserFormComponent } from './components/users/user-form/user-form.component';
import { AuthGuard } from './app/guards/auth.guard';

export const routes: Routes = [
  //{ path: '', redirectTo: '/login', pathMatch: 'full' }, 
  { path: 'login', component: LoginComponent },
  { path: '', component: HomeComponent,children:[

  
  { path: 'add-movie', component: MovieFormComponent, canActivate: [AuthGuard] },
{ path: 'movies', component: MoviesListComponent }, 
{ path: 'users', component: UsersListComponent, canActivate: [AuthGuard] },
  { path: 'add-user', component: UserFormComponent },
  ]},
  { path: '**', redirectTo: 'home' }

];
