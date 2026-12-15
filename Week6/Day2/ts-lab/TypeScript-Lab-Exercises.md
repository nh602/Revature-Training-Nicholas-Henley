# TypeScript Lab Exercises – Tuple, keyof and Utility Types

Dec 15, 2026 @Ashu

## Overview

These seven labs teach tuples, `keyof` and the built-in utility types `Partial`, `Pick`, `Omit`, `Required` and `Readonly`, plus a first look at decorators. Labs 1–6 are beginner exercises of about 15 minutes each; Lab 7 is a 30-minute challenge that combines Labs 1–5.

**By the end, learners can:**

- Store fixed-length, mixed-type data in a tuple and destructure it

- Restrict a function parameter to valid property names with `keyof`

- Derive new types from an interface instead of rewriting it

- Use the compiler to catch invalid keys, missing properties and illegal writes

**Prerequisites:** TypeScript basics (variables, interfaces, functions, template literals).

**Setup**

1. Install Node.js 18 or later, then run `npm install -g typescript tsx`.

2. Save each lab as its own file, such as `lab1.ts`. The `export {};` line makes each file a module, so names like `student` don't clash across files.

3. Type-check with `tsc --noEmit --strict lab1.ts`, then run with `npx tsx lab1.ts`.

**Submission:** a `.ts` file per lab that compiles with no errors under `--strict` (except the deliberate errors in Labs 5 and 7, which stays commented out) and prints the expected output exactly.

## Lab 1: Tuple – Student Information

**Level:** Beginner · **Concept:** a tuple is an array with a fixed length and a fixed type at each position.

**Problem:** Store student information using a tuple.

**Requirements**

1. Declare a tuple named `student`.

2. Store Student ID, Student Name and Marks.

3. Display all three values.

4. Use destructuring to extract the values.

5. Display the student's name in uppercase.

**Starter code**

```ts
export {};

// Declare a tuple


// Display student details


// Use destructuring


// Display name in uppercase
```

**Expected output**

```text
Student ID: 101
Student Name: Amit
Marks: 85
Student Name in Uppercase: AMIT
```

**Hints**

- The type annotation is `[number, string, number]`.

- Access values by index (`student[0]`) or destructure with `const [id, name, marks] = student;`.

**Try this:** assign `student = ["Amit", 101, 85];` and read the compiler error. Why does the order matter?

## Lab 2: keyof – Product Property Access

**Level:** Beginner · **Concept:** `keyof T` produces a union of T's property names, so only real keys are accepted.

**Problem:** Create a Product interface and use `keyof` to access product properties.

**Requirements**

1. Create a `Product` interface with `id`, `name`, `price` and `category`.

2. Create a type named `ProductKeys` using `keyof`.

3. Create a function `displayProductProperty()`.

4. Accept a product object and a valid property key.

5. Display the selected property value.

**Starter code**

```ts
export {};

interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

// Create ProductKeys using keyof


// Create product object


// Create displayProductProperty() function


// Call the function
```

**Expected output**

```text
Product Property: name
Value: Laptop

Product Property: price
Value: 55000
```

**Hints**

- `type ProductKeys = keyof Product;` equals `"id" | "name" | "price" | "category"`.

- Type the key parameter as `ProductKeys`, then read the value with `product[key]`.

- Print an empty line between the two calls with `console.log();`.

**Try this:** call `displayProductProperty(laptop, "brand")`. The compiler rejects it because `"brand"` is not a key of `Product`.

## Lab 3: Partial – Update Book Details

**Level:** Beginner · **Concept:** `Partial<T>` makes every property of T optional. That suits update objects, which carry only the fields that change.

**Problem:** Use `Partial` to update selected book properties without providing all properties.

**Requirements**

1. Create a `Book` interface with `id`, `title`, `author` and `price`.

2. Create a type named `UpdateBook` using `Partial`.

3. Create a book object.

4. Create an update object containing only the price.

5. Display the updated price.

**Starter code**

```ts
export {};

interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

// Create Partial utility type


// Create original book object


// Create update object


// Display updated details
```

**Expected output**

```text
Original Book Price: 500
Updated Book Price: 600
```

**Hints**

- `type UpdateBook = Partial<Book>;`

- Merge the two objects with spread syntax: `{ ...book, ...priceUpdate }`. Later properties overwrite earlier ones.

- Keep the original object unchanged so you can print both prices.

**Try this:** declare the update as `Book` instead of `UpdateBook`. Which properties does the compiler say are missing?

## Lab 4: Pick and Omit – Customer Information

**Level:** Beginner · **Concept:** `Pick<T, K>` keeps only the listed properties; `Omit<T, K>` keeps everything except them.

**Problem:** Create different customer data structures using `Pick` and `Omit`.

**Requirements**

1. Create a `Customer` interface with `id`, `name`, `email` and `password`.

2. Use `Pick` to create a type containing only `name` and `email`.

3. Use `Omit` to create a type excluding `password`.

4. Create objects using both types.

5. Display the customer information.

**Starter code**

```ts
export {};

interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

// Use Pick


// Use Omit


// Create objects


// Display details
```

**Expected output**

```text
Customer Contact Information:
Name: Priya
Email: priya@gmail.com

Customer Public Information:
ID: 101
Name: Priya
Email: priya@gmail.com
```

**Hints**

- List several keys as a union: `Pick<Customer, "name" | "email">`.

- `Omit<Customer, "password">` leaves `id`, `name` and `email`.

**Try this:** add `password: "secret"` to the public object. The compiler flags it as an unknown property, which is how `Omit` stops sensitive data leaking.

## Lab 5: Required and Readonly – Vehicle Registration

**Level:** Beginner · **Concept:** `Required<T>` removes every `?`; `Readonly<T>` blocks reassignment of every property. They can be nested: `Readonly<Required<T>>`.

**Problem:** Use `Required` and `Readonly` to manage vehicle registration information.

**Requirements**

1. Create a `Vehicle` interface with optional `id`, `brand` and `model`.

2. Use `Required` to make all properties mandatory.

3. Use `Readonly` to prevent modification.

4. Create a vehicle object.

5. Try modifying the vehicle's brand and observe the TypeScript error.

**Starter code**

```ts
export {};

interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

// Use Required


// Use Readonly


// Create vehicle object


// Display vehicle details


// Try modifying vehicle brand
```

**Expected output**

```text
Vehicle ID: 101
Vehicle Brand: Toyota
Vehicle Model: Innova
```

The modification attempt produces this compiler error. Comment that line out again before you submit:

```text
error TS2540: Cannot assign to 'brand' because it is a read-only property.
```

**Hints**

- Build `Readonly` on top of the `Required` type, not on `Vehicle`.

- Leave out `model` from the object to see what `Required` enforces.

**Try this:** `Readonly` is a compile-time check only. Is the object still mutable at runtime? Look up `Object.freeze()` to compare.

## Lab 6: Decorator – Method Call Logger

**Level:** Beginner · **Concept:** a decorator is a function, written as `@name` above a class member, that wraps or changes that member. This lab uses the standard decorators built into TypeScript 5 and later.

**Problem:** Create a `@log` decorator that prints a method's arguments and result every time it is called.

**Requirements**

1. Create a decorator function named `log`.

2. Inside it, return a new function that prints the method name and its arguments.

3. Call the original method and print its result.

4. Create a `Calculator` class with `add()` and `multiply()` methods, both decorated with `@log`.

5. Call both methods.

**Starter code**

```ts
export {};

// Create the log decorator
function log(originalMethod: any, context: ClassMethodDecoratorContext) {
    const methodName = String(context.name);

    // Return a replacement function that logs, then calls originalMethod

}

// Create the Calculator class


// Call the methods
```

**Expected output**

```text
Calling add with arguments: 10, 20
Result: 30

Calling multiply with arguments: 4, 5
Result: 20
```

**Hints**

- The replacement function takes `(this: any, ...args: any[])` so it works for any method.

- Run the real method with `originalMethod.call(this, ...args)` and return its result.

- Do not set `experimentalDecorators` in `tsconfig.json`; that switches to the older decorator style, and this code will not compile.

**Try this:** add a `subtract()` method with `@log`. You add one line and get logging for free.

## Lab 7 (Challenge): Library Inventory

**Level:** Intermediate · **Concept:** combine a tuple, `keyof` and the utility types in one small program.

**Problem:** Build a small library inventory in which each operation uses the type that fits it.

**Requirements**

1. Create a `LibraryItem` interface with `id`, `title`, `author`, `copies` and an optional `isbn`.

2. Derive these types from `LibraryItem` without retyping any property:

1. `NewItem` with `Omit` (no `id`; the program assigns it).

2. `ItemUpdate` with `Partial`, based on `NewItem`.

3. `ItemSummary` with `Pick` (only `title` and `author`).

4. `CatalogRecord` with `Readonly` and `Required`.

3. Create a labelled tuple type `Loan` for `[itemId, borrower, days]`.

4. Write `addItem(item: NewItem)`, `updateItem(id, changes: ItemUpdate)` and a generic `getField(item, key)` whose key uses `keyof LibraryItem`.

5. Add two books, change the copies of the second to 5, print two loans using destructuring, and print a catalog record (use `"N/A"` for a missing ISBN).

**Starter code**

```ts
export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

// Derived types: NewItem, ItemUpdate, ItemSummary, CatalogRecord


// Loan tuple type


const inventory: LibraryItem[] = [];
let nextId = 1;

// addItem(), updateItem(), getField()


// Add items and print inventory


// Update copies


// Print loans


// Print a read-only catalog record
```

**Expected output**

```text
Inventory:
1. Clean Code by Robert C. Martin (3 copies)
2. Refactoring by Martin Fowler (2 copies)

Updated copies of "Refactoring": 5

Loans:
Amit borrowed "Clean Code" for 14 days
Priya borrowed "Refactoring" for 7 days

Catalog Record: 2 | Refactoring | ISBN: N/A
```

**Hints**

- A labelled tuple reads `type Loan = [itemId: number, borrower: string, days: number];`.

- `function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K]` returns the exact type of the chosen property.

- `isbn: item.isbn ?? "N/A"` fills the gap that `Required` would otherwise reject.

## Solutions (instructor key)

Each solution below compiles under `tsc --strict` and prints its lab's expected output exactly. Lines that cause a deliberate compiler error stay commented out, with the error text beside them.

### Lab 1: Tuple

```ts
export {};

// Declare a tuple: [Student ID, Student Name, Marks]
let student: [number, string, number] = [101, "Amit", 85];

// Display student details
console.log(`Student ID: ${student[0]}`);
console.log(`Student Name: ${student[1]}`);
console.log(`Marks: ${student[2]}`);

// Use destructuring
const [id, name, marks] = student;

// Display name in uppercase
console.log(`Student Name in Uppercase: ${name.toUpperCase()}`);
```

### Lab 2: keyof

```ts
export {};

interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

// Create ProductKeys using keyof
type ProductKeys = keyof Product; // "id" | "name" | "price" | "category"

// Create product object
const laptop: Product = {
    id: 1,
    name: "Laptop",
    price: 55000,
    category: "Electronics",
};

// Create displayProductProperty() function
function displayProductProperty<K extends ProductKeys>(product: Product, key: K): Product[K] {
    console.log(`Product Property: ${key}`);
    console.log(`Value: ${product[key]}`);
    return product[key];
}

// Call the function
displayProductProperty(laptop, "name");
console.log();
displayProductProperty(laptop, "price");

// displayProductProperty(laptop, "brand");
// Error: Argument of type '"brand"' is not assignable to parameter of type 'keyof Product'.
```

### Lab 3: Partial

```ts
export {};

interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

// Create Partial utility type
type UpdateBook = Partial<Book>;

// Create original book object
const book: Book = {
    id: 1,
    title: "Clean Code",
    author: "Robert C. Martin",
    price: 500,
};

// Create update object
const priceUpdate: UpdateBook = { price: 600 };

// Display updated details
const updatedBook: Book = { ...book, ...priceUpdate };

console.log(`Original Book Price: ${book.price}`);
console.log(`Updated Book Price: ${updatedBook.price}`);
```

### Lab 4: Pick and Omit

```ts
export {};

interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

// Use Pick
type CustomerContact = Pick<Customer, "name" | "email">;

// Use Omit
type PublicCustomer = Omit<Customer, "password">;

// Create objects
const contact: CustomerContact = {
    name: "Priya",
    email: "priya@gmail.com",
};

const publicInfo: PublicCustomer = {
    id: 101,
    name: "Priya",
    email: "priya@gmail.com",
};

// Display details
console.log("Customer Contact Information:");
console.log(`Name: ${contact.name}`);
console.log(`Email: ${contact.email}`);
console.log();
console.log("Customer Public Information:");
console.log(`ID: ${publicInfo.id}`);
console.log(`Name: ${publicInfo.name}`);
console.log(`Email: ${publicInfo.email}`);
```

### Lab 5: Required and Readonly

```ts
export {};

interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

// Use Required
type RegisteredVehicle = Required<Vehicle>;

// Use Readonly
type LockedVehicle = Readonly<RegisteredVehicle>;

// Create vehicle object
const vehicle: LockedVehicle = {
    id: 101,
    brand: "Toyota",
    model: "Innova",
};

// Display vehicle details
console.log(`Vehicle ID: ${vehicle.id}`);
console.log(`Vehicle Brand: ${vehicle.brand}`);
console.log(`Vehicle Model: ${vehicle.model}`);

// Try modifying vehicle brand
// vehicle.brand = "Honda";
// Error: Cannot assign to 'brand' because it is a read-only property.
```

### Lab 6: Decorator

```ts
export {};

// Create the log decorator
function log(originalMethod: any, context: ClassMethodDecoratorContext) {
    const methodName = String(context.name);

    return function (this: any, ...args: any[]) {
        console.log(`Calling ${methodName} with arguments: ${args.join(", ")}`);
        const result = originalMethod.call(this, ...args);
        console.log(`Result: ${result}`);
        return result;
    };
}

// Create the Calculator class
class Calculator {
    @log
    add(a: number, b: number): number {
        return a + b;
    }

    @log
    multiply(a: number, b: number): number {
        return a * b;
    }
}

// Call the methods
const calc = new Calculator();
calc.add(10, 20);
console.log();
calc.multiply(4, 5);
```

### Lab 7: Library Inventory

```ts
export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

// Derived types
type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;
type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

function addItem(item: NewItem): LibraryItem {
    const created: LibraryItem = { id: nextId++, ...item };
    inventory.push(created);
    return created;
}

function updateItem(id: number, changes: ItemUpdate): LibraryItem | undefined {
    const index = inventory.findIndex((i) => i.id === id);
    if (index === -1) return undefined;
    inventory[index] = { ...inventory[index], ...changes };
    return inventory[index];
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K] {
    return item[key];
}

function toSummary(item: LibraryItem): ItemSummary {
    return { title: item.title, author: item.author };
}

function toCatalogRecord(item: LibraryItem): CatalogRecord {
    return { ...item, isbn: item.isbn ?? "N/A" };
}

// 1. Add items
addItem({ title: "Clean Code", author: "Robert C. Martin", copies: 3, isbn: "9780132350884" });
addItem({ title: "Refactoring", author: "Martin Fowler", copies: 2 });

console.log("Inventory:");
for (const item of inventory) {
    const s = toSummary(item);
    console.log(`${item.id}. ${s.title} by ${s.author} (${getField(item, "copies")} copies)`);
}

// 2. Update copies with Partial
const updated = updateItem(2, { copies: 5 });
console.log();
console.log(`Updated copies of "${updated?.title}": ${updated?.copies}`);

// 3. Loans as tuples
const loans: Loan[] = [
    [1, "Amit", 14],
    [2, "Priya", 7],
];
console.log();
console.log("Loans:");
for (const [itemId, borrower, days] of loans) {
    const title = inventory.find((i) => i.id === itemId)?.title;
    console.log(`${borrower} borrowed "${title}" for ${days} days`);
}

// 4. Read-only catalog record
const record = toCatalogRecord(inventory[1]);
console.log();
console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);
// record.copies = 10;
// Error: Cannot assign to 'copies' because it is a read-only property.
```
