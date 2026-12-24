import { Component } from '@angular/core';
import { Data } from '../../data';
import { CommonModule } from '@angular/common';

@Component({
  imports: [CommonModule],
  selector: 'app-employee-details',
  styleUrl: './employee-details.css',
  templateUrl: './employee-details.html',
})
export class EmployeeDetails {
  employees: any[] = []

  constructor() {
    const data = new Data();
    this.employees = data.getEmployees();
  }
}
