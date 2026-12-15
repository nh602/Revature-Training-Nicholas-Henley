// Retrieve return type of a function

function getEmployeeName(): string{
    return "AnyName";
}

type EmployeeName = ReturnType<typeof getEmployeeName>;
console.log(typeof getEmployeeName);

let name1 : EmployeeName = "Gordon";

console.log(typeof name1);

function getSalary(): number | null{
    return 99999999;
}

type Salary = ReturnType<typeof getSalary>;
console.log(typeof getSalary);

let salary1 : Salary = null;
console.log(typeof salary1);
