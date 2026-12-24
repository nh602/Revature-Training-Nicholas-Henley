import { Component, signal } from '@angular/core';
import { ProductDetail } from '../../components/product-detail/product-detail';
import { IProduct } from '../../models/product';

@Component({
  imports: [ProductDetail],
  selector: 'app-product-detail-page',
  styleUrl: './product-detail-page.css',
  templateUrl: './product-detail-page.html',
})
export class ProductDetailPage {
  product = signal<IProduct | null>(null);
}
