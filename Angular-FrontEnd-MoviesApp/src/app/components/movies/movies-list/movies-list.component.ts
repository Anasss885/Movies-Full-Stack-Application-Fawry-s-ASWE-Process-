import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-movies-list',
  standalone: true,
  imports: [CommonModule, RouterModule],   // ✅ أضفنا CommonModule + RouterModule
  templateUrl: './movies-list.component.html',
  styleUrl: './movies-list.component.css'
})
export class MoviesListComponent {
  movies = [
    {
      id: 1,
      imdb_id: 'tt0111161',
      title: 'The Shawshank Redemption',
      year: 1994,
      poster: 'https://m.media-amazon.com/images/M/MV5BMDFkYTc0MGEtZmRhMC00ZDI0LTliZTctN2NhYzQzYzM3ZjZlXkEyXkFqcGdeQXVyNDYyMDk5MTU@._V1_SX300.jpg',
      plot: 'Two imprisoned men bond over a number of years...'
    },
    {
      id: 2,
      imdb_id: 'tt0068646',
      title: 'The Godfather',
      year: 1972,
      poster: 'https://m.media-amazon.com/images/M/MV5BM2MyNjYxNmYtYTAwOC00ZjQzLWFmNTEtODM1ZWFmNjNkZGU3XkEyXkFqcGdeQXVyNjU0OTQ0OTY@._V1_SX300.jpg',
      plot: 'The aging patriarch of an organized crime dynasty...'
    },
    {
      id: 3,
      imdb_id: 'tt0468569',
      title: 'The Dark Knight',
      year: 2008,
      poster: 'https://m.media-amazon.com/images/M/MV5BN2EyZjM3N2UtYTAwZi00YjQ2LWFmNTEtODM1ZWFmNjNkZGU3XkEyXkFqcGdeQXVyNjU0OTQ0OTY@._V1_SX300.jpg',
      plot: 'When the menace known as the Joker wreaks havoc and chaos...'
    }
  ];
}
