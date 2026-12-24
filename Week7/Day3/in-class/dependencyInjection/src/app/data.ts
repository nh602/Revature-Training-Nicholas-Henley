import { inject, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Service()
export class Data {
    private http = inject(HttpClient);

    getPosts() {
        return this.http.get<any[]>("https://jsonplaceholder.typicode.com/posts")
    }

    getPhotos() {
        return this.http.get<any[]>("https://jsonplaceholder.typicode.com/photos")
    }
}
