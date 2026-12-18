function formatValue(value: string | number): string {
    if(typeof value === "string") {
        return value.toUpperCase();
    } else {
        return value.toFixed(2);
    }
}

// console.log(formatValue("asdf"));
// console.log(formatValue(1978.1234));

function describeError(error: unknown): string {
    if(error instanceof TypeError) {
        return "TypeError: " + error.message;
    } 
    if (error instanceof Error) {
        return "Error: " + error.message;
    } else {
        return "Mystery";
    }
}

console.log(describeError(new TypeError("This is a type error")));
console.log(describeError(new Error("This is an Error")));

function formatDate(input: Date | string): string {
    if(input instanceof Date) {
        return input.toDateString();
    }
    else {
        return input;
    }
}

console.log(formatDate(new Date(Date.now())));
console.log(formatDate("12/16/2026"));

type Fish = {name: string, swim: () => string};
type Bird = {name: string, fly: () => string};

function move(animal: Fish | Bird) {
    if("swim" in animal) {
        return animal.swim();
    }
    if ("fly" in animal) {
        return animal.fly();
    } 
    return "Never seen that animal before";
}

console.log(move({name: "Nemo", swim: () => {return "swish swish"}}))
console.log(move({name: "Heron", fly: () => {return "flap flap"}}))

// Truthiness
function greet(name: string | undefined): string {
    if(name) {
        return "Hello " + name + ".";
    } else {
        return "Hello, guest.";
    }
}

console.log(greet("Dante"));
console.log(greet(undefined));
console.log(greet(""));         // The empty string is treated as false
// console.log(greet(null));    // null not assignable to string / undefined


function showCount(count: number | undefined): string {
    if(count) {
        return `${count}`;
    }
    else {
        return "No Count";
    }
}

console.log(showCount(4));
console.log(showCount(undefined));
console.log(showCount(0));          // Runs "no count" -> evaluated as falsey

function toList(input: string | string[]): string[] {
    if(Array.isArray(input)) {
        return input;
    } else {
        return [input]
    }
}

console.log(toList("Single string type stuff"));
console.log(toList(["Array", "as", "a", "param"]));