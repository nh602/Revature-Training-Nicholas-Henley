// Task 4: Calculate a student's grade from marks.
const marks = 82;
let grade;

if (marks >= 90) {
  grade = "A";
} else if (marks >= 75) {
  grade = "B";
} else if (marks >= 50) {
  grade = "C";
} else {
  grade = "Fail";
}

console.log(`Marks: ${marks}`);
console.log(`Grade: ${grade}`);
