function myFunc(a,b) {
    return a/b;
}

const myFuncVal = myFunc(10, 20);
console.log(`Result of myFunc(10,20): ${myFuncVal}`);

// function as an expression
const square = function(x) {
    return x * x;
}

const squareVal = square(4);
console.log(`Result of square(4): ${squareVal}`);

// Function as a variable
function toCelsius(fahrenheit) {
    return (fahrenheit - 32) * (5 / 9);
}

let tempFahrenheit = 32;
console.log(`32F is ${toCelsius(tempFahrenheit)}C`);

// Arrow Functions
const hello = () => { return "Hello world" }
console.log(`hello: ${hello()}`)

const hello1 = (val) => { return `Hello ${val}`}
console.log(`hello1: ${hello1("Cognizant")}`);