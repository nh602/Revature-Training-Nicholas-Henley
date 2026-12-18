export {};

@EmployeeInfo
class Employee {
    id: number;
    name: string;
    department: string;

    constructor(id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    @ExecutionLogger
    displayDetails() {
        console.log(`ID: ${this.id} | NAME: ${this.name} | DEPARTMENT: ${this.department}`)
    }
}

function EmployeeInfo(constructor: Function) {
    console.log("Employee class Decorator has been executed");
    console.log("Class Name: " + constructor.name);
    console.log("Employee Class has been registered");
}

function ExecutionLogger(originalMethod:any, context: ClassMethodDecoratorContext) {
    return function (this: any, ...args: any[]) {
        console.log("method decorator executed.");
        console.log("Method name: " + String(context.name));
        console.log("Argument count: " + args.length);
        console.log("Arguments received: " + args);
        const result = originalMethod.call(this, ...args);
        return result;
    }
}

const emp1: Employee = new Employee(272, "Arianne", "Management");
emp1.displayDetails();