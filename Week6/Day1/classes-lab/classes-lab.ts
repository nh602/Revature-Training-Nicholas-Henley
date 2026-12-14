export {};

/*
Task 1
*/

class Book {
    title: string = "";
    author: string = "";

    constructor(title: string, author: string) {
        this.title = title;
        this.author = author;
    }

    getInfo(): string {
        return `${this.title} by ${this.author}`
    }
}

let b = new Book("Handmaids Tale", "Margaret Atwood");

console.log(`1. ${b.getInfo()}`)

/*
Task 2
*/

class LibraryMember {
    readonly memberId: string = "";
    private borrowedCount: number = 0;

    constructor(memberId: string) {
        this.memberId = memberId;
    }

    borrow(): void {
        if(this.borrowedCount > 2) console.log("2. Limit reached: you can borrow only 3 books");
        else this.borrowedCount++;
    }

    getBorrowedCount(): number {
        return this.borrowedCount;
    }
}

let lm = new LibraryMember("M-101");

lm.borrow();
lm.borrow();
lm.borrow();
lm.borrow();

console.log(`2. ${lm.memberId} has borrowed ${lm.getBorrowedCount()}`);

/*
Task 3
*/

class Laptop {
    public brand: string = "";
    private price: number = 0;

    constructor(brand: string, price: number) {
        this.brand = brand;
        this.price = price;
    }

    priceAfterDiscount(percent: number): number {
        return this.price - this.price * percent;
    }


}

let lp = new Laptop("Dell", 50000);
console.log(`3. ${lp.brand} after 10% discount: ${lp.priceAfterDiscount(.10)}`)

/*
Task 4
*/

class Result {
    private _score = 0;

    set score(value: number) {
        if(value < 0 || value > 100) {
            console.log("4. Invalid score:", value);
        }
        this._score = value;
    }

    get grade(): string {
        if(this._score > 90) {
            return "A";
        } else if (this._score > 75) {
            return "B";
        } else if (this._score > 50) {
            return "C";
        } else {
            return "F";
        }
    }
}

let r = new Result();
r.score = 120;
r.score = 82;
console.log(`4. Grade: ${r.grade}`);

/*
Task 5
*/

class IdGenerator {
    static nextId = 1;

    static generate(): string {
        let out = `EMP-${this.nextId}`;
        this.nextId++;
        return out;
    }
}

console.log(`5. ${IdGenerator.generate()} ${IdGenerator.generate()} ${IdGenerator.generate()}`)

/*
Task 6
*/

class Employee {
    name: string;
    salary: number;

    constructor(name: string, salary: number) {
        this.name = name;
        this.salary = salary;
    }

    describe(): string {
        return `${this.name} earns ₹${this.salary}`;
    }
}

class Manager extends Employee {
    teamSize: number;

    constructor(name: string, salary: number, teamSize: number) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    override describe(): string {
        return `${super.describe()} and manages ${this.teamSize} people`;
    }
}

const employee = new Employee("Ravi", 40000);
const manager = new Manager("Meera", 90000, 5);

console.log(`6. ${employee.describe()}`);
console.log(`6. ${manager.describe()}`);

/*
Task 7
*/

abstract class Vehicle {
    name: string;

    constructor(name: string) {
        this.name = name;
    }

    abstract wheels(): number;

    info(): string {
        return `${this.name} has ${this.wheels()} wheels`;
    }
}

class Car extends Vehicle {
    override wheels(): number {
        return 4;
    }
}

class Bike extends Vehicle {
    override wheels(): number {
        return 2;
    }
}

const vehicles: Vehicle[] = [
    new Car("Swift"),
    new Bike("Pulsar")
];

for (const vehicle of vehicles) {
    console.log(`7. ${vehicle.info()}`);
}

// new Vehicle("Test");

/*
Task 8
*/

interface Payable {
    pay(amount: number): string;
}

class UpiPayment implements Payable {
    upiId: string;

    constructor(upiId: string) {
        this.upiId = upiId;
    }

    pay(amount: number): string {
        return `Paid ₹${amount} using UPI (${this.upiId})`;
    }
}

class CardPayment implements Payable {
    lastFourDigits: string;

    constructor(lastFourDigits: string) {
        this.lastFourDigits = lastFourDigits;
    }

    pay(amount: number): string {
        return `Paid ₹${amount} using card ending ${this.lastFourDigits}`;
    }
}

const payments: Payable[] = [
    new UpiPayment("asha@okbank"),
    new CardPayment("4321")
];

for (const payment of payments) {
    console.log(`8. ${payment.pay(500)}`);
}

/*
An abstract class can contain real implementation and a class can extend only one
abstract class. An interface declares a contract and a class can implement many
interfaces.
*/

