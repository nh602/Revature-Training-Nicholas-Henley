export {};

let person: [string, number] = ['Nicholas', 24];

const [name, age] = person;

console.log(typeof person);
console.log(name.toUpperCase());
console.log(age * 2);

type point = readonly [x: number, y: number];

let origin: point = [0, 0];

console.log(origin);

// origin: point = [1, 1]; // Error: Cannot assign to 'origin' because it is a read-only property.