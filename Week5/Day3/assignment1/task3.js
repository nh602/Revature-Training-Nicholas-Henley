// Task 3: Find the largest of three numbers.
const firstNumber = 24;
const secondNumber = 57;
const thirdNumber = 42;

if (firstNumber >= secondNumber && firstNumber >= thirdNumber) {
  console.log(`Largest number: ${firstNumber}`);
} else if (secondNumber >= firstNumber && secondNumber >= thirdNumber) {
  console.log(`Largest number: ${secondNumber}`);
} else {
  console.log(`Largest number: ${thirdNumber}`);
}
