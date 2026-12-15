interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

const emp1: Employee = {id: 1, name: "Billy", salary: 10000, department: "Sanitation"};
console.log(emp1);

function updateEmployee(update: Partial<Employee>): Employee {
    return {...emp1, ...update};
}

const updatedEmployee = updateEmployee({salary: 35000});
console.log(updatedEmployee);

