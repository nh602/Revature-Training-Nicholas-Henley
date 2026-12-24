import { Service, signal, computed } from '@angular/core';
import { ICartItem } from '../models/cart-item';
import { IProduct } from '../models/product';

@Service()
export class CartStore {
    items = signal<ICartItem[]>([]);

    count = computed(() => 
        this.items().reduce((total, item) => total + item.quantity, 0)
    );

    total = computed(() =>
        this.items().reduce((total, item) => total + item.quantity * item.product.price, 0)
    );

    addToCart(product: IProduct) {
        this.items.update((items) => {
            const existing = items.find(item => item.product.id === product.id);

            if(existing) {
                return items.map((item) => {
                    return item.product.id === product.id
                        ? {...item, quantity: item.quantity + 1}
                        : item;
                })
            }

            return [...items, {product, quantity: 1}];
        })
    }

    removeFromCart(product: IProduct) {
        this.items.update((items) => {
            const existing = items.find(item => item.product.id === product.id);

            if(!existing) {
                return items;
            }

            if(existing.quantity === 1) {
                return items.filter(item => item.product.id !== product.id);
            }

            return items.map((item) => {
                return item.product.id === product.id
                    ? {...item, quantity: item.quantity - 1}
                    : item;
            });
        });
    }
}
