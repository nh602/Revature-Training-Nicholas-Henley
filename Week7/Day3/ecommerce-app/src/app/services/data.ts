import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Service()
export class Data {
    private http = inject(HttpClient);

    getProducts() {
        return this.http.get('https://fakestoreapi.com/products');
    }
}
