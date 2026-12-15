interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

const emp1 : Readonly<Employee> = {id: 500, name: "Loomis", salary: 200000, department: "Theater"};

console.log(emp1.name);
console.log(emp1.id);
console.log(emp1.salary);
console.log(emp1.department);
