import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { HomePage } from './pages/home-page/home-page';
import { ProductPage } from './pages/product-page/product-page';

@Component({
  imports: [RouterOutlet, HomePage, ProductPage],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('food-delivery-app');  
}
