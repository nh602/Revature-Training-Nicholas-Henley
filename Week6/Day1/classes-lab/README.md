# Lab Assignment: TypeScript Classes

**AI-Enabled Java Full Stack Development · TypeScript**
14 December 2026 · Based on `02-classes.ts`

| | |
|---|---|
| **Time** | About 1 hour (8 short tasks) |
| **What you need** | Node.js 18 or later and a code editor such as VS Code |
| **What to submit** | One file, `classes-lab.ts`, that runs with `npx tsx` and has no errors |

## Setup

```bash
npm init -y
npm install --save-dev typescript tsx
npx tsx classes-lab.ts
```

Start the file with `export {};`. Print every result with `console.log`. When a task asks you to show an error, write the line, read the error in your editor, then comment the line out.

## Key concepts

| Concept | What it means |
|---|---|
| Class | A blueprint for objects. It bundles data (fields) and behaviour (methods). `new` creates an object and runs the constructor. |
| `public` | Anyone can use it. This is the default. |
| `private` | Only code inside this class can use it. |
| `protected` | This class and the classes that extend it. |
| `readonly` | Set once, in the declaration or the constructor, then never changed. |
| Parameter properties | `constructor(public name: string)` declares and assigns the field in one step. |
| Getters and setters | `get x()` and `set x(v)` look like fields but run code, for example validation. |
| `static` | Belongs to the class itself, not to each object. |
| `extends` and `super` | A child class reuses its parent. `super(...)` must be called first in the child's constructor. |
| `abstract class` | A template you can't create with `new`. Subclasses must implement its abstract methods. |
| `implements` | The class promises to have everything the interface lists. |

## Tasks

### Task 1 – A basic class

**Concept:** A class has typed fields, a constructor and methods. `new ClassName(...)` creates an object.

1. Create a `Book` class with fields `title` and `author`, both strings.
2. Write a constructor that sets both fields.
3. Add a method `getInfo(): string` that returns `"<title> by <author>"`.
4. Create a book and print `getInfo()`.

**Expected output**

```
1. TypeScript Basics by Asha
```

### Task 2 – Access modifiers and readonly

**Concept:** `readonly` fields are set once; `private` fields can be used only inside the class.

1. Create a `LibraryMember` class with `readonly memberId: string` and `private borrowedCount = 0`.
2. Add `borrow()`: increase the count, but if the member already has 3 books, print `"Limit reached: you can borrow only 3 books"` instead.
3. Add `getBorrowedCount(): number`.
4. Call `borrow()` four times and print the count.
5. Show the errors: try to change `memberId`, and try to read `borrowedCount` from outside the class.

**Expected output**

```
2. Limit reached: you can borrow only 3 books
2. M-101 has borrowed 3
```

### Task 3 – Parameter properties

**Concept:** Writing `public` or `private` in front of a constructor parameter declares and assigns the field in one step.

1. Create a `Laptop` class using parameter properties: `public brand: string` and `private price: number`.
2. Add `priceAfterDiscount(percent: number): number`.
3. Create a Dell laptop priced 50000 and print its price after a 10% discount.

**Expected output**

```
3. Dell after 10% discount: 45000
```

### Task 4 – Getters and setters

**Concept:** A setter can check a value before storing it; a getter can calculate a value when it is read.

1. Create a `Result` class with `private _score = 0`.
2. Add `set score(value: number)`: if the value is below 0 or above 100, print `"Invalid score: <value>"` and don't store it.
3. Add `get grade(): string`: 90+ is A, 75+ is B, 50+ is C, otherwise F.
4. Set the score to 120, then to 82, and print the grade.

**Expected output**

```
4. Invalid score: 120
4. Grade: B
```

### Task 5 – Static members

**Concept:** A `static` member belongs to the class itself, so it is shared, not copied into each object.

1. Create an `IdGenerator` class with `static nextId = 1`.
2. Add `static generate(): string` that returns `"EMP-<number>"` and increases `nextId`.
3. Call `IdGenerator.generate()` three times, without creating an object.

**Expected output**

```
5. EMP-1 EMP-2 EMP-3
```

### Task 6 – Inheritance with extends and super

**Concept:** A child class reuses its parent. Call `super(...)` first in its constructor; mark a replaced method with `override`.

1. Create an `Employee` class with `name` and `salary`, and `describe()` that returns `"<name> earns ₹<salary>"`.
2. Create `Manager extends Employee` with an extra `teamSize`.
3. Override `describe()` in `Manager` to add `" and manages <teamSize> people"`. Use `super.describe()`.
4. Print `describe()` for one employee and one manager.

**Expected output**

```
6. Ravi earns ₹40000
6. Meera earns ₹90000 and manages 5 people
```

### Task 7 – Abstract classes

**Concept:** An abstract class is a template: it can't be created with `new`, and subclasses must implement its abstract methods.

1. Create `abstract class Vehicle` with a name, an abstract method `wheels(): number`, and `info()` that returns `"<name> has <wheels> wheels"`.
2. Create `Car` (4 wheels) and `Bike` (2 wheels) that extend `Vehicle`.
3. Put one of each in a `Vehicle[]` array and print `info()` for each.
4. Show the error: try `new Vehicle("Test")`.

**Expected output**

```
7. Swift has 4 wheels
7. Pulsar has 2 wheels
```

### Task 8 – Implementing an interface

**Concept:** `implements` makes a class promise to have everything the interface lists.

```ts
interface Payable {
  pay(amount: number): string;
}
```

1. Create a `UpiPayment` class (with a UPI id) and a `CardPayment` class (with the card's last four digits). Both implement `Payable`.
2. Put both in a `Payable[]` array and call `pay(500)` on each.

**Expected output**

```
8. Paid ₹500 using UPI (asha@okbank)
8. Paid ₹500 using card ending 4321
```

## Think about it

Answer in a comment at the end of your file: what is the difference between an abstract class and an interface? Hint: think about which one can contain real code, and how many of each a class can extend or implement.
