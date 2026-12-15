interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

const emp1: Employee = {id: 123123, name: "Sally", salary: 99999, department: "CEO"}

type PickedEmployee = Pick<Employee, "id" | "name">;

const emp2: PickedEmployee = {id: 22, name: "SDfasdf"}
console.log(emp2);