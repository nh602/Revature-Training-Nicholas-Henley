import { Component, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ActivatedRoute } from '@angular/router';
import { IProduct } from '../../models/product';
import { Data } from '../../services/data';
import { CommonModule } from '@angular/common';
import { filter, map, switchMap } from 'rxjs';
import { CartStore } from '../../services/cart-store';

@Component({
  imports: [CommonModule],
  selector: 'app-product-detail',
  styleUrl: './product-detail.css',
  templateUrl: './product-detail.html',
})
export class ProductDetail {
  product = signal<IProduct | null>(null);
  private data = inject(Data);
  private route = inject(ActivatedRoute);
  private cartStore = inject(CartStore);
  added = signal(false);

  constructor() {
    this.route.paramMap.pipe(
      map((params) => Number(params.get('id'))),
      filter((id) => Number.isInteger(id) && id > 0),
      switchMap((id) => this.data.getProduct(id)),
      takeUntilDestroyed(),
    ).subscribe((product) => {
      this.product.set(product);
    });
  }

  addToCart() {
    const product = this.product();

    if(product){ 
      this.cartStore.addToCart(product);
      this.added.set(true);
    }
  }
}
