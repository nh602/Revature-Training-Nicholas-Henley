type EmployeeName = string | null | undefined;

type RealEmployeeName = NonNullable<EmployeeName>;

let name1 : RealEmployeeName = "Jane";

// Error: Null is not assignable to type string
//let name2 : RealEmployeeName = null;
// Error: undefined is not assignable to type string
//let name3: RealEmployeeName = undefined;

interface Employee {
    id: number;
    name: string | null;
    salary: number | null | undefined;
    department: string;
}

type ValidEmployee = {
    id: number;
    name: NonNullable<Employee["name"]>;
    salary: NonNullable<Employee["salary"]>;
    department: string;
};

let emp1 : ValidEmployee = {id: 12, name: "Jotchua", salary: 260000, department: "Music"};
console.log(emp1);

// Error: Null and undefined are not assignable to these values
//let emp2 : ValidEmployee = {id: 24, name: undefined, salary: null, department: "Research"};
