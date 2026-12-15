// Awaited - extracts the resolved value type from a Promise

function getEmployeeName(): Promise<string> {
    return Promise.resolve("Jade");
}

type EmployeeName = Awaited<ReturnType<typeof getEmployeeName>>;

let name1: EmployeeName = "Lily";

console.log(name1);
console.log(typeof name1);