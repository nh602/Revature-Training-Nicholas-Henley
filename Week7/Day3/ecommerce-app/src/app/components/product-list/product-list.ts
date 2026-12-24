import { Component, inject, signal } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Observable } from 'rxjs';
import { Data } from '../../services/data';
import { Product } from '../../models/product';

@Component({
  imports: [CurrencyPipe, RouterLink],
  selector: 'app-product-list',
  styleUrl: './product-list.css',
  templateUrl: './product-list.html',
})
export class ProductList {
  private data = inject(Data);

  products = signal<Product[]>([]);

  constructor() {
    (this.data.getProducts() as Observable<Product[]>).subscribe((products) => {
      this.products.set(products);
    });
  }
}
