import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule, CommonModule],
  selector: 'app-employee-list',
  styleUrl: './employee-list.css',
  templateUrl: './employee-list.html',
})
export class EmployeeList {

  name = 'Mark smith';

  person = {
    firstName: 'Mark',
    lastName: 'Smith'
  }

  currentDate = new Date();

}
