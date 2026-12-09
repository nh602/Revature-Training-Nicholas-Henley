// Task 8: Count the vowels in a string.
function countVowels(text) {
  const vowels = "aeiou";
  let count = 0;

  for (const character of text.toLowerCase()) {
    if (vowels.includes(character)) {
      count++;
    }
  }

  return count;
}

const text = "Hello World";
console.log(`"${text}" has ${countVowels(text)} vowels.`);
