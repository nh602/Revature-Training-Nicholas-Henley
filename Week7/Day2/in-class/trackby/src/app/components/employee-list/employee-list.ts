import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  imports: [CommonModule],
  selector: 'app-employee-list',
  styleUrl: './employee-list.css',
  templateUrl: './employee-list.html',
})
export class EmployeeList {
  employees: any[] = [];

  constructor() {
    this.employees=[
      {id: 1, name: "John Doe", position: "Developer"},
      {id: 2, name: "John Snow", position: "Developer"},
      {id: 3, name: "John Crow", position: "Developer"},
      {id: 4, name: "John Flow", position: "Developer"}
    ]
  }

  refreshData() {
    this.employees=[
      {id: 1, name: "John Doe", position: "Developer"},
      {id: 2, name: "John Snow", position: "Developer"},
      {id: 3, name: "John Crow", position: "Developer"},
      {id: 4, name: "John Flow", position: "Developer"},
      {id: 5, name: "John Slow", position: "Developer"}
    ]
  }
  
  trackById(employee:any) {
    return employee.id;
  }
}
