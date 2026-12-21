import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { MainContent } from './components/main-content/main-content';
import { ProfileCard } from './components/profile-card/profile-card';
import { ContactForm } from './components/contact-form/contact-form';

@Component({
  imports: [RouterOutlet, MainContent, ProfileCard, ContactForm],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('profilepage');
}
