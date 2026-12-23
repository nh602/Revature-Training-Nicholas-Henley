import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { ProductList } from '../../components/product-list/product-list';

@Component({
  imports: [Navbar, ProductList],
  selector: 'app-product-page',
  styleUrl: './product-page.css',
  templateUrl: './product-page.html',
})
export class ProductPage {

}
