// Task 7: Perform operations on an array of numbers.
const numbers = [12, 5, 8, 21, 3];

const sum = numbers.reduce((total, number) => total + number, 0);
const largest = numbers.reduce(
  (maximum, number) => (number > maximum ? number : maximum),
  numbers[0]
);
const evenNumbers = numbers.filter((number) => number % 2 === 0);

console.log(`Array: [${numbers.join(", ")}]`);
console.log(`Sum: ${sum}`);
console.log(`Largest element: ${largest}`);
console.log(`Even numbers: [${evenNumbers.join(", ")}]`);
