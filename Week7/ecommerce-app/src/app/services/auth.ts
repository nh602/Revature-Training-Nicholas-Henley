import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Service()
export class Auth {
    http = inject(HttpClient);

    register(username: string, email: string, password: string) {
        return this.http.post('https://fakestoreapi.com/users', {username, email, password});
    }

    login(username: string, password: string){
        return this.http.post<{ token: string }>('https://fakestoreapi.com/auth/login', {username, password});
    }

    logout() {
        localStorage.removeItem('token');
    }

    isLoggedIn() {
        return !!localStorage.getItem('token');
    }
}
