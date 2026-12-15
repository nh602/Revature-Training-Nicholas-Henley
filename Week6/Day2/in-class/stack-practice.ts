
class Stack<T> {
    private arr: T[] = [];

    push(item: T) {
        this.arr.push(item);
    }

    pop(): T | undefined {
        return this.arr.pop();
    }

    display(): T[] {
        return this.arr;
    }
}


let nums: Stack<number> = new Stack<number>();
nums.push(1);
nums.push(2);
nums.push(3);
nums.push(4);

let strs: Stack<string> = new Stack<string>();
strs.push("Hello");
strs.push("World!");

console.log(`nums: ${nums.display()}`)
nums.pop();
console.log(`nums after pop: ${nums.display()}`)

console.log(`strs: ${strs.display()}`)