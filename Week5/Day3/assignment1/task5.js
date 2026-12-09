// Task 5: Return the factorial of a number using a loop.
function factorial(n) {
  if (!Number.isInteger(n) || n < 0) {
    return "Factorial is not defined for negative or non-integer numbers.";
  }

  let result = 1;

  for (let i = 2; i <= n; i++) {
    result *= i;
  }

  return result;
}

const number = 5;
console.log(`Factorial of ${number}: ${factorial(number)}`);
