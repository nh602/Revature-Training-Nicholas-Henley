# Lab Assignment: Numeric and String Enums

*AI-Enabled Java Full Stack Development · TypeScript*

Restrict values to a fixed set of named options.

- **Time:** About 45 minutes (8 short tasks)
- **What you need:** Node.js 18 or later and a code editor such as VS Code
- **What to submit:** One file, `enums-lab.ts`, that runs with `npx tsx` and has no errors

## Setup

```bash
npm init -y
npm install --save-dev typescript tsx
npx tsx enums-lab.ts
```

Start the file with `export {};`. Print every result with `console.log`. When a task asks you to show an error, write the line, read the error in your editor, then comment the line out.

## Key concepts

| Concept | What it means |
|---|---|
| Enum | A named set of constants. A variable with an enum type can hold only those values. |
| Numeric enum | Members are numbers. Without values, they count up from 0. |
| Custom numbers | You can set any number. A member with no value is the previous value + 1. |
| Reverse mapping | Numeric enums only: `Direction[2]` gives the member's name, `"Left"`. |
| String enum | Every member must be given a string value, such as `Pending = "PENDING"`. |
| Type safety | Only enum members are accepted. A raw string, even a matching one, is an error. |
| Naming | Enum names and members use PascalCase: `OrderStatus.Shipped`. |

## Part A: Numeric enums

### Task 1: Default numbering

**Concept:** Members without values are numbered from 0, going up by 1.

1. Create `enum Direction` with the members `Up`, `Down`, `Left` and `Right`, with no values.
2. Print the value of each member.

**Expected output**

```
1. 0 1 2 3
```

### Task 2: Setting your own numbers

**Concept:** You can give members numbers. A member without a value is the previous value + 1.

1. Create `enum Priority` with `Low = 1`, then `Medium` and `High` with no values.
2. Create `enum HttpStatus` with `OK = 200`, `NotFound = 404` and `ServerError = 500`.
3. Print all three priorities and `HttpStatus.NotFound`.

**Expected output**

```
2. 1 2 3 | 404
```

### Task 3: Reverse mapping

**Concept:** A numeric enum also maps numbers back to names: `Direction[2]` gives `"Left"`.

1. Print `Direction[2]`.
2. A database has stored the number 3 for a priority. Use reverse mapping to print the name it stands for.

**Expected output**

```
3. Left
3. Saved value 3 means: High
```

### Task 4: Using a numeric enum in a function

**Concept:** Numeric enum values can be compared, because they are numbers.

1. Write `isUrgent(priority: Priority): boolean` that returns `true` for `High` and above.
2. Call it with `Priority.Low` and `Priority.High`.
3. Show the error: try `isUrgent("High")`.

**Expected output**

```
4. false true
```

## Part B: String enums

### Task 5: A string enum

**Concept:** Every member gets a string value, which stays readable at runtime.

1. Create `enum OrderStatus` with `Pending = "PENDING"`, `Shipped = "SHIPPED"` and `Delivered = "DELIVERED"`.
2. Create a variable `status: OrderStatus`, set it to `Pending`, then change it to `Shipped` and print it.
3. Show the error: try `status = "SHIPPED"`. Even a matching string is rejected.

**Expected output**

```
5. SHIPPED
```

### Task 6: A switch over a string enum

**Concept:** A `switch` with one case per member handles each option by name.

1. Write `getMessage(s: OrderStatus): string` with a `switch` that returns a message for each status:
   - Pending: `"Your order is being prepared"`
   - Shipped: `"Your order is on the way"`
   - Delivered: `"Your order has arrived"`
2. Print the message for `OrderStatus.Shipped`.

**Expected output**

```
6. Your order is on the way
```

### Task 7: Listing the values

**Concept:** `Object.values` and `Object.keys` work on enums, but numeric enums also contain their reverse mappings.

1. Print `Object.values(OrderStatus)`.
2. Print `Object.keys(Direction)`. Notice the extra number keys.
3. Print only the names of `Direction` by keeping the keys that are not numbers: `isNaN(Number(key))`.

**Expected output**

```
7. [ 'PENDING', 'SHIPPED', 'DELIVERED' ]
7. [ '0', '1', '2', '3', 'Up', 'Down', 'Left', 'Right' ]
7. [ 'Up', 'Down', 'Left', 'Right' ]
```

### Task 8: Checking a plain string

**Concept:** Data from an API or a form arrives as a plain string, so check it before treating it as an enum.

1. Write `toOrderStatus(input: string): OrderStatus | undefined`.
2. Return the matching status if `input` is one of the enum's values, otherwise `undefined`.
3. Call it with `"DELIVERED"` and `"LOST"`.

**Expected output**

```
8. DELIVERED undefined
```

## Think about it

Answer in a comment at the end of your file: when would you choose a numeric enum, and when a string enum? Hint: think about Tasks 3 and 4, and about what a log file or an API response would show for each.
