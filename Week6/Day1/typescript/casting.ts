const input : unknown = "Hello";
const len = (input as string).length;
// console.log(len);

// console.log("input type:",typeof input);
// console.log("len type:", typeof len);

const temp : unknown = "40";
const num = temp as number;
// console.log("num type:", typeof num);

const numOfTemp = Number(temp);
// console.log("numOfTemp type:", typeof numOfTemp);

function shout(value: unknown): string {
    if (typeof value === "string") return value.toUpperCase();
    else return "Not a string";
}

// console.log(shout(temp));
// console.log(shout("This is a string"));
// console.log(shout(numOfTemp));

const age = "25";
const newAge = age as unknown as string;

// console.log(`${age} | ${typeof age}`);
// console.log(`${newAge} | ${typeof newAge}`);

interface User {
    name: string,
    email: string,
}

const json = `{"name": "Nick", "email": "Nick@email.com"}`
const user = JSON.parse(json) as User;

console.log(typeof user);
console.log(user.name);
console.log(user.email);