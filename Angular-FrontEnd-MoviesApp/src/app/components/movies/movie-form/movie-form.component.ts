import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-movie-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './movie-form.component.html',
  styleUrls: ['./movie-form.component.css']
})
export class MovieFormComponent {
  newMovie = {
    imdb_id: '',
    title: '',
    year: null,
    poster: '',
    plot: ''
  };

  onSubmit() {
    console.log('Movie added:', this.newMovie);
    alert(`Movie "${this.newMovie.title}" added!`);
    // reset form
    this.newMovie = { imdb_id: '', title: '', year: null, poster: '', plot: '' };
  }
}
