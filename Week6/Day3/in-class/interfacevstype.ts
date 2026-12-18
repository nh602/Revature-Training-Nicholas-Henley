interface UserInterface {
    id: number,
    name: string
}

type UserType = {
    id: number,
    name: string
}

// Can interchange between type and interface when the two have the same structure
const user1: UserInterface = {id: 240, name: "Walter"}
const user2: UserType = {id: 400, name: "Claire"}
const user3: UserInterface = user2;
const user4: UserType = user1;

console.log(user1);
console.log(user2);
console.log(user3);
console.log(user4);

console.log("\ninterface and type with extends\n")
interface Person {
    name: string;
}

interface Employee extends Person {
    id: number;
}

type PersonT = {
    name: string
}

type EmployeeT = {id: number} & PersonT;

const emp1: Employee = {id: 99, name: "Emily"}
const emp2: EmployeeT = {id: 71, name: "Tei"}

console.log("Interface object:", emp1);
console.log("Type Object:", emp2);

// Can we extend interface with a type?

interface Manager extends PersonT {
    teams: string[]
}

const manager1: Manager = {name: "Kasha", teams: ["Salvage", "engineering"]}
console.log("\nInterface extending a type")
console.log(manager1);

// only type can use union
type id = string | number;
const id1: id = "9837-M";
const id2: id = 91222;

console.log("\n Only types can use union\n")
console.log(id1);
console.log(id2);

// Literal Union
type Status = "ACTIVE" | "INACTIVE" | "BANNED";

const status1: Status = "ACTIVE";
// Error: NOT IN STATUS is not in literal union type
// const status2: Status = "NOT IN STATUS"; 

// Tuples
type Point = [x: number, y: number]
const source: Point = [0, 0];

console.log(source[0])

console.log("\nFunction Type\n");
type Greeter = (name: string) => string;
const greet: Greeter = (name: string) => {
    return "Welcome, " + name + "!";
}

console.log(greet("Marisa"));

console.log("\nRead-only Interfaces\n")
interface Order {
    readonly id: string;
    readonly createdAt: Date;
    status: "PENDING" | "SHIPPED" | "CANCELLED"
    notes?: string;                             // optional
}

const order1: Order = {id: "UPC123123", createdAt: new Date(Date.now()), status: "PENDING"};


console.log(order1);

order1.status = "SHIPPED";
order1.notes = "Checked";

console.log(order1);

console.log("\nConside an Interface as Read Only\n")

interface Settings {
    theme: "LIGHT" | "DARK"
    formSize: number;
}

const set1: Settings = {
    theme: "DARK",
    formSize: 20
}

set1.formSize = 30;
console.log(set1.formSize);

// Not allowed since we wrapped interface in Readonly
// function printSetting(setting: Readonly<Settings>) {
//     setting.formSize = 99;
// }