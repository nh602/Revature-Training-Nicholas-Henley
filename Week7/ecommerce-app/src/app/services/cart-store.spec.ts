import { TestBed } from '@angular/core/testing';
import { CartStore } from './cart-store';
import { IProduct } from '../models/product';

describe('CartStore', () => {
  let service: CartStore;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CartStore);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should increment the quantity of an existing cart item', () => {
    const product: IProduct = {
      id: 1,
      title: 'Test product',
      price: 10,
      description: 'Test description',
      category: 'Test category',
      image: 'test.jpg',
      rating: { rate: 4, count: 10 }
    };

    service.addToCart(product);
    service.addToCart(product);

    expect(service.items()).toEqual([{ product, quantity: 2 }]);
  });

  it('should decrement the quantity of an existing cart item', () => {
    const product: IProduct = {
      id: 1,
      title: 'Test product',
      price: 10,
      description: 'Test description',
      category: 'Test category',
      image: 'test.jpg',
      rating: { rate: 4, count: 10 }
    };

    service.addToCart(product);
    service.addToCart(product);
    service.removeFromCart(product);

    expect(service.items()).toEqual([{ product, quantity: 1 }]);
  });

  it('should remove a cart item when its quantity reaches zero', () => {
    const product: IProduct = {
      id: 1,
      title: 'Test product',
      price: 10,
      description: 'Test description',
      category: 'Test category',
      image: 'test.jpg',
      rating: { rate: 4, count: 10 }
    };

    service.addToCart(product);
    service.removeFromCart(product);

    expect(service.items()).toEqual([]);
  });
});
