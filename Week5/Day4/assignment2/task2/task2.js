function isValidJSON(text) {
  try {
    JSON.parse(text);
    return true;
  } catch (error) {
    console.log(error.message);
    return false;
  }
}

const samples = [
  '{"name": "Asha", "age": 25}',
  "{'name': 'Asha'}",
  '{"name": "Asha", "age": 25,}',
  "[1, 2, 3]",
  '{name: "Asha"}',
];

samples.forEach((sample) => {
  console.log(sample, isValidJSON(sample));
});

// "{'name': 'Asha'}" breaks the rule that JSON strings must use double quotes.
// '{"name": "Asha", "age": 25,}' breaks the rule that trailing commas are not allowed.
// '{name: "Asha"}' breaks the rule that object property names must be double-quoted strings.
