import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { vi } from 'vitest';
import { CartPage } from './cart-page';
import { CartStore } from '../../services/cart-store';

describe('CartPage', () => {
  let component: CartPage;
  let fixture: ComponentFixture<CartPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CartPage],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(CartPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should display the cart total', () => {
    const cart = TestBed.inject(CartStore);
    cart.addToCart({
      id: 1,
      title: 'Test Product',
      price: 12.5,
      description: '',
      category: '',
      image: '',
      rating: { rate: 0, count: 0 },
    });
    cart.addToCart({
      id: 1,
      title: 'Test Product',
      price: 12.5,
      description: '',
      category: '',
      image: '',
      rating: { rate: 0, count: 0 },
    });

    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('.cart-total').textContent)
      .toContain('$25.00');
  });

  it('should print the cart when checkout is clicked', () => {
    const cart = TestBed.inject(CartStore);
    const consoleSpy = vi.spyOn(console, 'log').mockImplementation(() => {});
    cart.addToCart({
      id: 1,
      title: 'Test Product',
      price: 12.5,
      description: '',
      category: '',
      image: '',
      rating: { rate: 0, count: 0 },
    });
    fixture.detectChanges();

    fixture.nativeElement.querySelector('.cart-total button').click();

    expect(consoleSpy).toHaveBeenCalledWith(cart.items());
    consoleSpy.mockRestore();
  });
});
