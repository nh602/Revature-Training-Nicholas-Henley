# Prompt
**I prompted the agent with the following to generate a lesson / assignment set to learn more about first class functions.**

> Teach me first-class functions in JavaScript through short, runnable examples showing assignment, passing as arguments, returning functions, storage in collections, higher-order functions, callbacks, and closures.
> Explain each concept clearly and contrast it with a simple non-first-class approach, including realistic use cases and common mistakes.
> Use an interactive lesson loop: give me progressively harder exercises, wait for my code or answers, then provide specific feedback and hints as needed.
> Finish with a mixed challenge combining a higher-order function and a closure, review my solution, and summarize the key ideas in JavaScript.


**Below is the lesson it generated:**
# JavaScript First-Class Functions: Interactive Lesson

JavaScript functions are **first-class values**: they can be assigned to variables, passed to functions, returned from functions, and stored in collections like any other value.

Run the examples in Node.js or a browser console. Comments show expected output.

## 1. Assignment

```js
function double(n) {
  return n * 2;
}

const multiplyByTwo = double;

console.log(multiplyByTwo(5)); // 10
```

`multiplyByTwo` refers to the same function as `double`. Calling either name invokes the same function.

**Non-first-class contrast:** A language without function values might require you to call a named operation through a switch or identifier rather than passing the operation itself.

```js
function multiply(operation, n) {
  if (operation === "double") return n * 2;
  if (operation === "triple") return n * 3;
  throw new Error("Unknown operation");
}
console.log(multiply("double", 5)); // 10
```

The string approach is less flexible: adding operations requires changing `multiply`.

**Use case:** Use named function variables for event handlers, formatters, validators, and strategies.

**Common mistake:** Writing `const result = double(5);` stores `10`, not the function. Writing `const fn = double;` stores the function; writing `const fn = double();` calls it immediately.

## 2. Passing Functions as Arguments

```js
function applyOperation(n, operation) {
  return operation(n);
}

const square = n => n * n;
console.log(applyOperation(4, square)); // 16
console.log(applyOperation(4, n => n + 10)); // 14
```

The function receiving `operation` does not need to know how it is implemented.

**Non-first-class contrast:** A manually implemented command would duplicate operations instead of selecting behavior dynamically.

```js
function applySquare(n) {
  return n * n;
}

function applyAddTen(n) {
  return n + 10;
}

console.log(applySquare(4)); // 16
console.log(applyAddTen(4)); // 14
```

**Use case:** A report renderer can receive a formatting function, or a test runner can receive a test function.

**Common mistake:** Passing `square()` instead of `square` calls `square` with `undefined` and passes its result, usually too early.

## 3. Returning Functions

```js
function makeMultiplier(factor) {
  return function (n) {
    return n * factor;
  };
}

const timesThree = makeMultiplier(3);
console.log(timesThree(7)); // 21
```

`makeMultiplier` creates and returns a new function. The returned function also captures `factor`.

**Non-first-class contrast:** Without returned functions, you might create many fixed-named functions such as `timesTwo`, `timesThree`, or repeat multiplication inside a caller.

**Use case:** Return configured validators, formatters, logging functions, or API clients.

**Common mistake:** Returning `n * factor` directly instead of returning a function:

```js
function makeFixedDoubler() {
  return n => n * 2;
}

const doubles = makeFixedDoubler();
console.log(doubles(5)); // 10
```

## 4. Storage in Collections

```js
const operations = [
  n => n + 1,
  n => n * 2,
  n => n * n
];

console.log(operations.map(operation => operation(3))); // [4, 6, 9]
```

An object can map names to functions too:

```js
const converters = {
  poundsToKg: pounds => pounds * 0.453592,
  kgToPounds: kg => kg / 0.453592
};

console.log(converters.poundsToKg(10)); // 4.53592
```

**Non-first-class contrast:** Fixed `if` branches would select behavior; a collection makes behavior look-up and extension simpler.

**Use case:** Command handlers, routing tables, menu actions, converters, and plugin registries.

**Common mistake:** Calling a function too early while building a collection:

```js
const wrong = { action: 5 };
// wrong.action() throws TypeError because 5 is not a function
```

Prefer `const handlers = { save: () => "saved" };` and call `handlers.save()` later.

## 5. Higher-Order Functions and Callbacks

A **higher-order function** accepts or returns another function. A **callback** is a function supplied for later invocation.

```js
function transform(values, transformValue) {
  const result = [];
  for (const value of values) {
    result.push(transformValue(value));
  }
  return result;
}

const doubled = transform([1, 2, 3], n => n * 2);
console.log(doubled); // [2, 4, 6]

console.log([1, 2, 3].map(n => n * 2)); // [2, 4, 6]
```

Here `transformValue` is the callback, and `transform` is a higher-order function.

**Non-first-class contrast:** A loop can only perform hard-coded behavior. A higher-order function separates iteration from transformation.

**Use case:** `map`, `filter`, `reduce`, sorting, event listeners, asynchronous work, retries, and middleware.

**Common mistake:** Using a callback that changes `length`, `this`, or shared state unexpectedly. Prefer return values and pure functions unless mutation is intentional.

```js
setTimeout(() => console.log("Delayed callback"), 200);
```

Callbacks may run synchronously or later; do not assume they run immediately.

## 6. Closures

A **closure** is a function plus the surrounding lexical variables it can access, even after the outer function has returned.

```js
function makeCounter(start = 0) {
  let count = start;

  return function () {
    count += 1;
    return count;
  };
}

const counter = makeCounter(10);
console.log(counter()); // 11
console.log(counter()); // 12
```

The closure remembers `count`. Two counters created by separate calls have separate state:

```js
const a = makeCounter();
const b = makeCounter();
console.log(a()); // 1
console.log(b()); // 1
console.log(a()); // 2
```

**Non-first-class contrast:** A plain object or global variable can store state, but a closure keeps state private and associates it with a specific returned function.

**Use case:** Counters, private configuration, memoization, per-request state, and function factories.

**Common mistake:** Sharing one mutable variable incorrectly with callbacks.

```js
const bad = [];
for (var i = 1; i <= 3; i++) {
  bad.push(() => i);
}
console.log(bad.map(fn => fn())); // [4, 4, 4]

const good = [];
for (let i = 1; i <= 3; i++) {
  good.push(() => i);
}
console.log(good.map(fn => fn())); // [1, 2, 3]
```

Use `let` for block-scoped loop variables, or explicitly capture a value in a factory.

# Interactive Exercises

## Exercise 1: Assignment and Passing

Write code that:

1. Defines `addFive(n)`.
2. Assigns it to `formatScore`.
3. Defines `apply(value, fn)`.
4. Calls `apply(10, formatScore)` and prints `15`.

Wait here and send me your code.

## Exercise 2: Returning a Function

Create `makeGreeter(greeting)` so these calls work:

```js
const hello = makeGreeter("Hello");
console.log(hello("Maya")); // Hello, Maya!
```

Send your implementation and one additional example.

## Exercise 3: Collections

Given:

```js
const actions = {
  add: (a, b) => a + b,
  multiply: (a, b) => a * b
};
```

Write `runAction(name, a, b)` that looks up the function and calls it. Add a realistic error for an unknown name.

When you answer, include expected output for both successful and unknown operations.

## Exercise 4: Higher-Order Function

Write `keepMatching(values, predicate)` that returns a new array containing values for which `predicate(value)` is `true`. It must not mutate `values`.

Then use it to find even numbers from `[1, 2, 3, 4, 5]`.

## Exercise 5: Closure

Create `makeRateLimiter(limit)`.

- It returns a function that accepts no arguments.
- Each call increases an internal count.
- The returned function reports `"allowed"` until the limit is reached.
- Once calls exceed `limit`, it reports `"blocked"`.
- Separate limiters must have separate counts.

Send code and a small test that proves the counters are independent.

# Mixed Challenge

Build `makePriceCalculator(taxRate)`.

1. It returns a function.
2. The returned function accepts an array of prices.
3. Inside the returned function, use a higher-order function (`map`, `filter`, or `reduce`) to calculate and return the total with tax.
4. The function must capture `taxRate` in a closure.
5. Use the higher-order function to calculate `subtotal`, then the tax.

Example target:

```js
const checkout = makePriceCalculator(0.10);
console.log(checkout([10, 20, 5])); // 38.5
```

The function is allowed to use `reduce`, `map`, and `filter`, but it should not access variables outside the returned function except for the captured `taxRate`.

Send your solution. I will review it for:

- Whether tax is applied to the subtotal
- Closure isolation
- Higher-order function usage
- Edge cases
- Readability
- Common mistakes

# Key Summary

- **First-class:** functions are values that can be assigned, passed, returned, and stored.
- **Function assignment:** a variable can reference a function without calling it.
- **Passing:** a receiving function can call a supplied callback.
- **Callback:** a function supplied to be executed later or by another function.
- **Higher-order function:** a function that receives or returns another function.
- **Returning functions:** factories create specialized behavior.
- **Collections:** arrays and objects can organize reusable operations.
- **Closure:** a function remembers variables from the scope where it was created.
- **Loop variables:** prefer `let` for per-iteration closure state.
- **Mistakes to avoid:** parentheses, mutation assumptions, fixed branch logic, and global state.