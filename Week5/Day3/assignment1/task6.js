// Task 6: Reverse a string.
function reverseString(text) {
  let reversed = "";

  for (let i = text.length - 1; i >= 0; i--) {
    reversed += text[i];
  }

  return reversed;
}

const original = "hello";
console.log(`Original: ${original}`);
console.log(`Reversed: ${reverseString(original)}`);
