printstuff();

let y = 10;
console.log(y);

console.log("================ DATATYPES");

let n = 123;
let m = 1.2313;

console.log(n / 0);         // Inf
console.log("Nick" / 2);    // NaN

let str = "Hello";
let str2 = " Some String";

let str3 = `We are going to embed another string ${str}`;

console.log(str3);

function printstuff() {
    let str = "stuff"
    console.log(str);
}

let a = null;
console.log(a);