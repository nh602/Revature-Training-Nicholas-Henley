interface Employee {
    id: number,
    name: string;
    salary: number;
    department: string;
}

type OmitEmployee = Omit<Employee, "id"|"department">;

const emp1: OmitEmployee = {name: "Sdasdf", salary: 21234}

console.log(emp1);