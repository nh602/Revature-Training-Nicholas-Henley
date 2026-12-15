function displayAny(t: any) {
    return t;
}

const result1 = displayAny(1);
// console.log(typeof result1);
// console.log(result1);

function display<T>(value: T) {
    return value;
}

const r1 = display<number>(2);
const r2 = display<string>("Hi");
const r3 = display<boolean>(true);
const r4 = display(4);

// console.log(`r1: ${r1} r2: ${r2} r3: ${r3} r4: ${r4}`)

function getFirst<T>(items: T[]): T | undefined {
    if (items.length == 0) {
        return undefined;
    } else {
        return items[0];
    }
}

// console.log(`Get First in Arr: ${getFirst([1,2,3])}`);
// console.log(getFirst([1, 2, 3]));
// console.log(getFirst(['E', 'Q', 'R']));
// console.log(getFirst([true, false, false]));
// console.log(getFirst([]));

function combine<T, U>(first: T, second: U): [T, U] {
    return [first, second];
}

const student = combine("Alice", 20);
const employee = combine("Joan", 22);

// console.log(student);
// console.log(employee);

function getLen<T>(items: T[]): number {
    return items.length
}

// console.log(getLen([3, 4, 5, 6]));

function getLongest<T extends {length: number}>(first: T, second: T): T {
    return first.length > second.length ? first : second;
}

//console.log(getLongest("Three", "Two"));
//console.log(getLongest([5, 6, 7, 8], [1, 2, 3]));
// Fails: lacks a length property
//console.log(getLongest(true, false));

class Box<T>{
    private value : T;
    constructor(value: T){
        this.value = value;
    }
    getValue(): T{
        return this.value;
    }
}

const boxedString: Box<string> = new Box("Box");
// console.log(boxedString);
// console.log(boxedString.getValue());
// console.log(3);

// Default generic type
interface Container<T = string> {
    value: T
}

const stringContainer: Container = {value: "someString"};
console.log(stringContainer.value);

const numberContainer: Container<number> = {value: 3};
console.log(numberContainer.value);