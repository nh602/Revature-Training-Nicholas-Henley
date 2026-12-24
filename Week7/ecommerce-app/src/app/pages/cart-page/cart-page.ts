import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { CartStore } from '../../services/cart-store';
import { RouterLink } from '@angular/router';

@Component({
  imports: [CommonModule, RouterLink],
  selector: 'app-cart-page',
  styleUrl: './cart-page.css',
  templateUrl: './cart-page.html',
})
export class CartPage {
  cart = inject(CartStore);

  checkout() {
    console.log(this.cart.items());
  }
}
