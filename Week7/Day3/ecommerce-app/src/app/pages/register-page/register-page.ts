import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { IUser } from '../../models/user';
import { Auth } from '../../services/auth';

@Component({
  imports: [FormsModule, CommonModule],
  selector: 'app-register-page',
  styleUrl: './register-page.css',
  templateUrl: './register-page.html',
})
export class RegisterPage {

  userModel: IUser = {}
  auth = inject(Auth);

  onSubmitHandler() {
    this.auth.register(this.userModel.firstName!, this.userModel.email!, this.userModel.password!).subscribe((res) => {
      console.log(res);
    })
  }
}
