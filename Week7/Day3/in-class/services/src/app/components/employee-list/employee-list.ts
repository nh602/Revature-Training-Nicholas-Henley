import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Data } from '../../data';

@Component({
  imports: [CommonModule],
  selector: 'app-employee-list',
  styleUrl: './employee-list.css',
  templateUrl: './employee-list.html',
})
export class EmployeeList {
  employees: any[] = [];

  constructor() {
    const data = new Data();
    this.employees = data.getEmployees();
  }
}
