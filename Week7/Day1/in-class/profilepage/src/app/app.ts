import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { MainContent } from './components/main-content/main-content';
import { ProfileCard } from './components/profile-card/profile-card';
import { ContactForm } from './components/contact-form/contact-form';
import { Footer } from './components/footer/footer';

@Component({
  imports: [RouterOutlet, MainContent, ProfileCard, ContactForm, Footer],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('profilepage');
}
