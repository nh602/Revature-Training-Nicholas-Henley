import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { IProduct } from '../models/product';

@Service()
export class Data {
    private http = inject(HttpClient);

    getProducts() {
        return this.http.get('https://fakestoreapi.com/products');
    }

    getProduct(id: number) {
        return this.http.get<IProduct>(`https://fakestoreapi.com/products/${id}`);
    }
}
