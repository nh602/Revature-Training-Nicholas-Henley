function employeeDetails(id: number, name: string, salary: number, department: string) : void {
    console.log(`ID: ${id}, Name: ${name}, Salary: ${salary}, Department: ${department}`);
}

type EmployeeParameter = Parameters<typeof employeeDetails>;

// retains sequence of extracted parameters from the function signature
let empParam: EmployeeParameter = [12, "Jotchua", 260000, "Music"];

console.log(empParam);