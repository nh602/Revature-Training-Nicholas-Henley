let username: string = "John";
let age: number = 25;
console.log(`username: ${username}`);
console.log(`age: ${age}`);
// username = 55;
let flag: boolean = true;
console.log(`Flag: ${flag}`);

function addNums(a: number, b: number) {
    return a + b;
}

let result: number = addNums(5,6);
console.log(`Result: ${result}`);

let data: any = 100;
console.log("data:", data);

let value: unknown = "Welcome to typescipt";
console.log("value:", value);

value = 100;
if (typeof value === "string") {
    console.log(value.toUpperCase())
} else {
    console.log("Not a string");
}

function display(): void {
    console.log("This is the display function");
}

display();

let uName: string | null = "Bob";
console.log("uName:", uName);

uName = null;
console.log("uName:", uName);

let newAge: number | undefined;
console.log("NewAge:", newAge);

newAge = 90;
console.log("NewAge:", newAge);

// function throwError(): never {
//     throw new Error("Something went wrong");
// }
// throwError();

