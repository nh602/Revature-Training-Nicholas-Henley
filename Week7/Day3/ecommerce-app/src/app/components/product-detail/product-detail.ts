import { Component, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ActivatedRoute } from '@angular/router';
import { IProduct } from '../../models/product';
import { Data } from '../../services/data';
import { CommonModule } from '@angular/common';
import { filter, map, switchMap } from 'rxjs';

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
}
