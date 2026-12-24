import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Posts } from './components/posts/posts';
import { Photos } from './components/photos/photos';

@Component({
  imports: [RouterOutlet, Posts, Photos],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('myapp');
}
