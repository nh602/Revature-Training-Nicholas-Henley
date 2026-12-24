import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { IUser } from '../../models/user';

@Component({
  imports: [FormsModule, CommonModule],
  selector: 'app-register-page',
  styleUrl: './register-page.css',
  templateUrl: './register-page.html',
})
export class RegisterPage {

  userModel: IUser = {}

  onSubmitHandler() {
    console.log(this.userModel);
  }
}
