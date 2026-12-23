import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule, CommonModule],
  selector: 'app-test',
  styleUrl: './test.css',
  templateUrl: './test.html',
})
export class Test {
  successClass = 'text-success'
  
  hasError = false;
  isSpecial = true;

  customClass = {
    'text-danger': this.hasError,
    'text-success': !this.hasError,
    'text-special': this.isSpecial
  }
}
