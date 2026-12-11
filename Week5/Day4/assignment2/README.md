# Assignment 2: JSON & HTTP in JavaScript

**Name:** ____________________  **Roll No:** __________  **Date:** __________

Source: `week5/day4-5/Assignment2-js-json-http.docx` (Revature-TRNG-2500-AIJAVAFSD)

## Instructions

- Solve all 10 tasks. They cover Topics 23–26: JSON, Promises, the Fetch API and async/await.
- Save each solution in a separate file (`task1.js`, `task2.js`, …). Tasks 6, 7, 9 and 10 also need an HTML page (`task6.html`, …) that loads the script.
- Tasks 1–5 run in the browser console or with Node.js. Tasks 6–10 call the free test API <https://jsonplaceholder.typicode.com> (no key needed).
- For every network call, check `res.ok` and handle errors with `.catch()` or `try / catch`.
- Use `console.log()` to display results, and add comments to explain your code.

## Tasks

### Task 1: JSON Round Trip
Write the JS code that creates a product object with the properties `id`, `name`, `price`, `inStock`, `tags` (an array), `createdOn` (`new Date()`), `discount` (`undefined`) and a method `getLabel()`.

1. Convert it to a string with `JSON.stringify()` and print the string.
2. Convert the string back with `JSON.parse()` and print the resulting object.
3. In a comment, explain what happened to `getLabel()`, `discount` and `createdOn`, and why.

### Task 2: Valid or Invalid JSON?
Write the JS function `isValidJSON(text)` that returns `true` if the string is valid JSON and `false` otherwise. Use `JSON.parse()` inside `try / catch`, and print the error message for invalid input. Test it with these strings:

```js
'{"name": "Asha", "age": 25}'
"{'name': 'Asha'}"
'{"name": "Asha", "age": 25,}'
'[1, 2, 3]'
'{name: "Asha"}'
```

For each invalid string, add a comment naming the JSON syntax rule it breaks.

### Task 3: Read Nested JSON
The string below is an order as it would arrive from a Spring Boot back end. Write the JS code that parses it and:

```js
const orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},
  "items": [{"item": "Pen", "price": 20, "qty": 5},
            {"item": "Book", "price": 350, "qty": 2},
            {"item": "Bag", "price": 900, "qty": 1}]}';
```

1. Prints the customer's name and city.
2. Prints each item as `"Pen × 5 = ₹100"` using `map()` and a template literal.
3. Calculates and prints the order total using `reduce()`.
4. Adds a `status: "PLACED"` property and prints the updated order as formatted JSON using `JSON.stringify(order, null, 2)`.

### Task 4: Create a Promise – Check Stock
Write the JS function `checkStock(item, qty)` that returns a new Promise. Use the stock object `{ pen: 10, book: 3, bag: 0 }` and `setTimeout` to simulate a 1-second delay.

- Resolve with `"<qty> <item>(s) available"` if enough stock exists.
- Reject with `new Error("Out of stock: <item>")` otherwise.
- Call it three times with `.then()`, `.catch()` and `.finally()` (`"Stock check complete"`).
- Print `"Checking stock..."` before the calls and observe the order in which the messages appear. Explain the order in a comment.

### Task 5: Promise Chaining – Checkout Flow
Write three functions that each return a Promise and resolve after 500 ms:

- `login(username)` resolves with a user object `{ id: 1, name: username }`; it rejects if `username` is empty.
- `getCart(user)` resolves with an array of cart items for that user.
- `placeOrder(cart)` resolves with a receipt string that includes the number of items and the total.

Chain them with `.then()` so each step uses the result of the previous one, with a single `.catch()` at the end. Run it once with a valid username and once with an empty string, and show that later steps are skipped when login fails.

### Task 6: Fetch GET – User Directory
Create `task6.html` with a "Load Users" button and an empty `<div id="result">`. In `task6.js`, write a function that uses `fetch()` with `.then()` to get `https://jsonplaceholder.typicode.com/users` and:

- Converts the response with `response.json()`.
- Displays each user's `name`, `email` and `address.city` as a card in `#result`, using `createElement` and `textContent` (not `innerHTML`).
- Shows "Loading..." while the request is in progress and an error message if the request fails.

### Task 7: Fetch with Error Handling
Write the JS function `getPost(id)` that fetches `https://jsonplaceholder.typicode.com/posts/{id}`.

- If `res.ok` is false, throw an `Error` that includes `res.status`.
- Display the post title and body on the page on success, or `"Post not found (404)"` on failure.
- Add an input box and a button so the user can type an ID. Test with IDs 1, 50 and 999.
- In a comment, explain why `fetch()` does not reject on a 404 response by itself.

### Task 8: Fetch POST – Create a Post
Write the JS code that sends a POST request to `https://jsonplaceholder.typicode.com/posts` to create a new post.

- Set `method: "POST"` and the header `"Content-Type": "application/json"`.
- Send the body `{ title, body, userId: 1 }` using `JSON.stringify()`.
- Print the JSON returned by the server and the `id` it assigned to the new post.
- Also print `res.status` and, in a comment, explain what the status code means.

### Task 9: Rewrite with async / await
Rewrite Task 7 as an async function `getPostAsync(id)` using `await`, with:

- `try / catch` for errors and `finally` to hide the "Loading..." message.
- The same `res.ok` check and the same output as Task 7.

Then write a second async function that loads posts 1, 2 and 3 one after another with `await` inside a `for...of` loop, printing each title as it arrives.

### Task 10: Parallel Requests with Promise.all – User Dashboard
Create `task10.html` with an input for a user ID (1–10) and a "Show Dashboard" button. Write an async function that fetches these three URLs in parallel using `Promise.all`:

- `https://jsonplaceholder.typicode.com/users/{id}`
- `https://jsonplaceholder.typicode.com/posts?userId={id}`
- `https://jsonplaceholder.typicode.com/todos?userId={id}`

Then:

- Display the user's name and company name.
- Display the number of posts and the titles of the first three posts.
- Display the todos as `"X of Y completed"` using `filter()`.
- Handle errors with `try / catch` and show a message if any request fails.
- Use `console.time()` and `console.timeEnd()` to compare the time taken by `Promise.all` with three sequential `await`s. Note the result in a comment.
