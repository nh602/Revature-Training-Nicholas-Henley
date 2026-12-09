// Task 9: Create a student object and calculate the average marks.
const student = {
  name: "Avery",
  rollNo: 101,
  marks: [85, 90, 78],

  getAverage() {
    const total = this.marks.reduce((sum, mark) => sum + mark, 0);
    return total / this.marks.length;
  },
};

console.log(`Student Name: ${student.name}`);
console.log(`Roll Number: ${student.rollNo}`);
console.log(`Marks: [${student.marks.join(", ")}]`);
console.log(`Average Marks: ${student.getAverage()}`);
