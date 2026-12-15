interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

type EmployeeKey = keyof Employee;
let key1: EmployeeKey = 'id'; // Valid
let key2: EmployeeKey = 'name'; // Valid
let key3: EmployeeKey = 'salary'; // Valid
let key4: EmployeeKey = 'department'; // Valid

// let key5: EmployeeKey = 'position'; // Error: Type '"position"' is not assignable to type 'EmployeeKey'.

console.log(`Employee Keys: ${key1}, ${key2}, ${key3}, ${key4}`);

function displayEmployeeProperty(key: EmployeeKey) {
    console.log(key);
}

displayEmployeeProperty('id'); // Valid
displayEmployeeProperty('name');
displayEmployeeProperty('salary');
displayEmployeeProperty('department');

// Error: Argument of type '"position"' is not assignable to parameter of type 'EmployeeKey'.
// displayEmployeeProperty('position'); 