import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { ReactiveFormsModule, Validators, FormBuilder } from '@angular/forms';
import { Auth } from '../../services/auth';
import { Router } from '@angular/router';

@Component({
  imports: [ReactiveFormsModule, CommonModule],
  selector: 'app-login-page',
  styleUrl: './login-page.css',
  templateUrl: './login-page.html',
})
export class LoginPage {
  // loginForm: FormGroup = new FormGroup({
  //   email: new FormControl(''),
  //   password: new FormControl('')
  // })
  private fb = inject(FormBuilder);
  private auth = inject(Auth);

  private router = inject(Router);

  loginForm = this.fb.group({
    // email: this.fb.control<string | null>(null, [
    //   Validators.required,
    //   Validators.email,
    // ]),
    username: this.fb.control<string | null>(null, [Validators.required]),
    password: this.fb.control<string | null>(null, [
      Validators.required,
      Validators.minLength(6),
    ]),
  })

  // get email() {
  //   return this.loginForm.get('email');
  // }

  get username() {
    return this.loginForm.get('username');
  }

  get password() {
    return this.loginForm.get('password');
  }

  onSubmitHandler() {
    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();
      return;
    }

    // const email = this.loginForm.controls.email.value;
    const username = this.loginForm.controls.username.value;
    const password = this.loginForm.controls.password.value;

    if (username === null || password === null) {
      return;
    }

    this.auth.login(username, password).subscribe({
      next: (response) => {
        localStorage.setItem('token', response.token);
        console.log(response);
        this.router.navigate(['/']);
      },
      error: (error) => console.error(error),
    });
  }
}
