// Four callback functions
function addition(a, b) {
  return a + b;
}

function subtraction(a, b) {
  return a - b;
}

function multiplication(a, b) {
  return a * b;
}

function division(a, b) {
  if (b === 0) {
    throw new Error("Cannot divide by zero");
  }
  return a / b;
}

// Higher-order function: receives another function (callback) as a parameter
function calculate(a, b, operation) {
  return operation(a, b);
}

// Pass the function itself (no parentheses) so calculate can call it
console.log("Addition:      ", calculate(20, 10, addition));
console.log("Subtraction:   ", calculate(20, 10, subtraction));
console.log("Multiplication:", calculate(20, 10, multiplication));
console.log("Division:      ", calculate(20, 10, division));
