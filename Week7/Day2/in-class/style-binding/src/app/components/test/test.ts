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
  specialColor='#ccc';

  hasError=true;

  customStyle = {
    backgroundColor: 'yellow',
    fontSize: '40px',
    color: 'blue'
  }
}
