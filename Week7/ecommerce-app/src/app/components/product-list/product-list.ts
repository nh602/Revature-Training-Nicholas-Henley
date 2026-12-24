import { Component, inject, signal } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Observable } from 'rxjs';
import { Data } from '../../services/data';
import { IProduct } from '../../models/product';

@Component({
  imports: [CurrencyPipe, RouterLink],
  selector: 'app-product-list',
  styleUrl: './product-list.css',
  templateUrl: './product-list.html',
})
export class ProductList {
  private data = inject(Data);

  products = signal<IProduct[]>([]);

  constructor() {
    (this.data.getProducts() as Observable<IProduct[]>).subscribe((products) => {
      this.products.set(products);
    });
  }
}
