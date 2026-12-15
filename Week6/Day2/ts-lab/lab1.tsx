export {};

// Declare Tuple
const student: [number, string, number] = [1, "John Doe", 99];

// Display student details
console.log(`Student ID: ${student[0]}`);
console.log(`Student Name: ${student[1]}`);
console.log(`Marks: ${student[2]}`);

// Use destructuring
const [id, name, marks] = student;

// display student name in uppercase
console.log(`Student Name in Uppercase: ${name.toUpperCase()}`);