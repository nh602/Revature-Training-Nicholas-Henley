# Assignment 1: JavaScript Basics

## Instructions

- Solve all 10 tasks.
- Save each solution in a separate .js file (task1.js, task2.js, …).
- Use `console.log()` to display the output of each program.
- Add comments to explain your code.

## Tasks

### Task 1: Calculate Simple Interest

Write the JS code to calculate the simple interest for a given principal, rate of interest and time period.

- Use the formula: SI = (P × R × T) / 100
- Print the simple interest and the total amount (P + SI).

### Task 2: Even or Odd

Write the JS code to check whether a given number is even or odd and print the result.

### Task 3: Largest of Three Numbers

Write the JS code to find the largest of three given numbers using if...else statements.

### Task 4: Grade Calculator

Write the JS code that takes a student's marks (0–100) and prints the grade using a switch or if...else if ladder:

- 90 and above: A
- 75 to 89: B
- 50 to 74: C
- Below 50: Fail

### Task 5: Factorial of a Number

Write the JS function `factorial(n)` that returns the factorial of a given number using a loop.

### Task 6: Reverse a String

Write the JS function that takes a string and returns it reversed. Example: "hello" → "olleh".

### Task 7: Array Operations

Write the JS code that, for a given array of numbers such as `[12, 5, 8, 21, 3]`, finds:

- The sum of all elements
- The largest element
- A new array containing only the even numbers (use `filter()`)

### Task 8: Count Vowels

Write the JS function that counts and returns the number of vowels (a, e, i, o, u) in a given string.

### Task 9: Student Object

Write the JS code to create a student object with the properties `name`, `rollNo` and `marks` (an array of 3 subject marks).

- Add a method `getAverage()` that returns the average of the marks.
- Print the student's details and average.

### Task 10: Employee and PermanentEmployee – Implement Inheritance

Write the JS code to implement inheritance using classes:

- Create a class `Employee` with the properties `name`, `id` and `salary`, and a method `displayDetails()`.
- Create a class `PermanentEmployee` that extends `Employee` and adds a `bonus` property.
- Use `super()` in the `PermanentEmployee` constructor.
- Override `displayDetails()` in `PermanentEmployee` to also show the bonus and total salary (salary + bonus).
- Create an object of each class and call `displayDetails()`.
