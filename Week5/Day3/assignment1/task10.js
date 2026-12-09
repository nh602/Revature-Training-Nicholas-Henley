// Task 10: Demonstrate inheritance with employee classes.
class Employee {
  constructor(name, id, salary) {
    this.name = name;
    this.id = id;
    this.salary = salary;
  }

  displayDetails() {
    console.log(`Name: ${this.name}`);
    console.log(`ID: ${this.id}`);
    console.log(`Salary: ${this.salary}`);
  }
}

class PermanentEmployee extends Employee {
  constructor(name, id, salary, bonus) {
    super(name, id, salary);
    this.bonus = bonus;
  }

  displayDetails() {
    console.log(`Name: ${this.name}`);
    console.log(`ID: ${this.id}`);
    console.log(`Salary: ${this.salary}`);
    console.log(`Bonus: ${this.bonus}`);
    console.log(`Total Salary: ${this.salary + this.bonus}`);
  }
}

const employee = new Employee("Jordan", "E1001", 50000);
const permanentEmployee = new PermanentEmployee("Taylor", "P1002", 60000, 8000);

console.log("Employee:");
employee.displayDetails();
console.log("\nPermanent Employee:");
permanentEmployee.displayDetails();
