# JavaScript Basics Assignment Prompts

## Task 1: Calculate Simple Interest

Create a standalone JavaScript file named `task1.js`. Declare variables for a principal, an annual interest rate, and a time period. Calculate simple interest using `(P * R * T) / 100`, calculate the total amount as principal plus simple interest, and print both values using `console.log()`. Add concise comments explaining the calculation.

## Task 2: Even or Odd

Create `task2.js` with a named numeric variable. Use an `if...else` statement to determine whether the number is evenly divisible by 2, then use `console.log()` to print whether the number is even or odd. Include a comment explaining the divisibility check.

## Task 3: Largest of Three Numbers

Create `task3.js` that declares three numeric values and uses `if...else` statements to find the largest. Handle ties by printing the shared largest value correctly. Print the result with `console.log()` and add a brief comment describing the comparison logic.

## Task 4: Grade Calculator

Create `task4.js` that stores marks from 0 through 100 and determines the grade with an `if...else if` ladder: 90 or above is A, 75 through 89 is B, 50 through 74 is C, and below 50 is Fail. Print both the marks and grade using `console.log()`. Add concise comments for the grade ranges.

## Task 5: Factorial of a Number

Create `task5.js` defining a `factorial(n)` function that uses a loop to calculate the factorial of a non-negative integer and returns the result. Return or reject invalid negative or non-integer inputs clearly, then call the function with a sample value and print the result using `console.log()`. Explain the loop and base result in comments.

## Task 6: Reverse a String

Create `task6.js` with a function that accepts a string and returns a reversed copy without using a built-in reverse method on the string. Iterate through the characters from the end, build the result, and return it. Test the function with `"hello"`, and print both the original and reversed values with `console.log()`. Add concise comments.

## Task 7: Array Operations

Create `task7.js` using the array `[12, 5, 8, 21, 3]`. Calculate the sum with `reduce()`, find the largest element by comparing values, and create a separate even-number array with `filter()`. Print the original array, sum, largest element, and even-number array using `console.log()`. Include comments that identify each operation.

## Task 8: Count Vowels

Create `task8.js` with a function named `countVowels(text)` that counts lowercase and uppercase instances of `a`, `e`, `i`, `o`, and `u` and returns the total count. Test it with `"Hello World"` and print the text and vowel count using `console.log()`. Add comments explaining the normalization and counting approach.

## Task 9: Student Object

Create `task9.js` containing a student object with `name`, `rollNo`, and `marks` properties. The `marks` property must be an array of three subject marks. Add a `getAverage()` method that returns the average of the array values. Print the student's name, roll number, marks, and average using `console.log()`. Add concise comments for the object structure and average calculation.

## Task 10: Employee and PermanentEmployee

Create `task10.js` implementing a JavaScript `Employee` class with `name`, `id`, and `salary` properties and a `displayDetails()` method that prints those values. Create a `PermanentEmployee` class that extends `Employee`, adds a `bonus` property, calls `super()` in its constructor, and overrides `displayDetails()` to print the inherited details, bonus, and total salary. Instantiate both classes with representative values, call `displayDetails()` on each object, and use `console.log()` for all output. Add comments describing inheritance and the override.
