class Product {
    id: number = 0;
    name: string = "";
    price: number = 0;

    constructor (id: number, name: string, price: number) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    display (): string {
        return `ID: ${this.id} | Name: ${this.name} | Price: ${this.price}`;
    }
}

let p1 = new Product(1, "Test", 0.99);
// console.log(p1.name);
// console.log(p1.display());

class BankAccount {
    readonly accountNumber: string = "";
    private balance: number = 0;
    protected Bank: string = "Wells Fargo";

    constructor(accNum: string) {
        this.accountNumber = accNum;
    }

    deposit(amount: number): void {
        if(amount < 0) throw new Error("Amount value must be positive.");
        else this.balance += amount;
    }

    getBalance() : number {
        return this.balance;
    }
}

let account = new BankAccount("123");
// account.deposit(-1); // Causes exception
account.deposit(100);

// console.log(`${account.getBalance()}`)

// Static member belongs to a class (not object)
class Counter {
    static count: number = 0;
    static increment() : number{
        return Counter.count++;
    }
}

// console.log(Counter.count); // 0
Counter.increment();
Counter.increment();
// console.log(Counter.count); // 2


// Inheritence in TS
class Person {
    name: string = "";
    age: number = 0;
    constructor(name: string, age: number) {
        this.name = name;
        this.age = age;
    }

    greet() : string{
        return "Hello there";
    }
}

class Student extends Person {
    course: string = "";
    constructor(name: string, age: number, course: string) {
        super(name, age);
        this.course = course;
    }

    greet() : string {
        return super.greet() + ` I am a student studying ${this.course}`;
    }
}

let s1 = new Student("Nick", 24, "Data structures");
// console.log(s1.greet());

abstract class Shape {
    length: number = 1;
    abstract area(): number;

    describe(): string {
        return "This is the abstract shape class";
    }
}

class Circle extends Shape {
    radius:number = 1.;

    constructor(radius: number) {
        super();
        this.radius = radius;
    }

    area() : number {
        return Math.PI * this.radius ** 2;
    }
}

class Rectangle extends Shape {
    width: number = 1;
    height: number = 1;

    constructor(width: number, height: number) {
        super();
        this.width = width;
        this.height = height;
    }

    area(): number {
        return this.width * this.height;
    }
}

const shapes: Shape[] = [new Circle(1.5), new Rectangle(3, 5)];

// shapes.forEach(shape => console.log(shape.describe()));
// shapes.forEach(shape => console.log(shape.area()));

interface Printable {
    print() : string;
}

class Invoice implements Printable {
    id: number = 0;
    total: number = 0;

    constructor(id: number, total: number) {
        this.id = id;
        this.total = total;
    }

    print(): string {
        return `ID: ${this.id} | Total: ${this.total}`;
    }
}

let in1 = new Invoice(1, 100);
console.log(in1.print());

export {};