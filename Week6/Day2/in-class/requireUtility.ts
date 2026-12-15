interface Employee {
    id?: number;
    name?: string;
    salary?: number;
    department?: string;
}

type CompleteEmployee = Required<Employee>;

const employee: CompleteEmployee = {id: 1001, name: "Brojo", salary: 30000, department: "Logistics"}