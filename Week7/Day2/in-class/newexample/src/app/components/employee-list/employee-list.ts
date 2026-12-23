import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { TitlePipe } from '../../title.pipe';

@Component({
  imports: [CommonModule, TitlePipe],
  selector: 'app-employee-list',
  styleUrl: './employee-list.css',
  templateUrl: './employee-list.html',
})
export class EmployeeList {
  employees = [
    { id: 'emp101', name: 'John', gender: 'Male', salary: 5000, dateOfBirth: '1990-01-01'},
    { id: 'emp101', name: 'BoB', gender: 'Male', salary: 5000, dateOfBirth: '1981-01-01'},
    { id: 'emp101', name: 'ChArlie', gender: 'Male', salary: 5000, dateOfBirth: '1990-01-01'},
    { id: 'emp101', name: 'Samantha', gender: 'Female', salary: 5000, dateOfBirth: '1990-01-01'}
  ]

  refreshData() {

  }
}
