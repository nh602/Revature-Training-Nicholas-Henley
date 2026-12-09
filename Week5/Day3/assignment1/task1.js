// Task 1: Calculate simple interest and the total amount.
const principal = 10000;
const rate = 5;
const time = 2;

const simpleInterest = (principal * rate * time) / 100;
const totalAmount = principal + simpleInterest;

console.log(`Simple Interest: ${simpleInterest}`);
console.log(`Total Amount: ${totalAmount}`);
