import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { vi } from 'vitest';
import { LoginPage } from './login-page';
import { Auth } from '../../services/auth';

describe('LoginPage', () => {
  let component: LoginPage;
  let fixture: ComponentFixture<LoginPage>;
  let authMock: { login: ReturnType<typeof vi.fn> };

  beforeEach(async () => {
    authMock = {
      login: vi.fn().mockReturnValue(of({ token: 'test-token' })),
    };

    await TestBed.configureTestingModule({
      imports: [LoginPage],
      providers: [{ provide: Auth, useValue: authMock }],
    }).compileComponents();

    fixture = TestBed.createComponent(LoginPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should submit the username and password', () => {
    const consoleSpy = vi.spyOn(console, 'log').mockImplementation(() => {});
    localStorage.clear();
    component.loginForm.setValue({
      username: 'test-user',
      password: 'secret1',
    });

    component.onSubmitHandler();

    expect(authMock.login).toHaveBeenCalledWith('test-user', 'secret1');
    expect(consoleSpy).toHaveBeenCalledWith({ token: 'test-token' });
    expect(localStorage.getItem('token')).toBe('test-token');
    consoleSpy.mockRestore();
  });
});
