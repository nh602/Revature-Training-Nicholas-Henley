import { Component } from '@angular/core';
import { ProductList } from '../../components/product-list/product-list';

@Component({
  imports: [ProductList],
  selector: 'app-product-page',
  styleUrl: './product-page.css',
  templateUrl: './product-page.html',
})
export class ProductPage {

}
