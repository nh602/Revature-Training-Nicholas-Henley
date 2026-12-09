let myArray = [1, 2, 3, 4];

console.log(`myArray before push ${myArray}`)

myArray.push(5);
console.log(`myArray after push ${myArray}`);

myArray.pop();
console.log(`myArray after pop ${myArray}`);

myArray.shift();
console.log(`myArray after shift ${myArray}`);

myArray.unshift(0);
console.log(`myArray after unshift ${myArray}`);

myArray.splice(1, 2, 5);
console.log(`myArray after splice ${myArray}`);

myArray.sort((x, y) => x - y)
console.log(`myArray after sorting ${myArray}`);

myArray.reverse();
console.log(`myArray after reversing ${myArray}`);


let arr = [1, 2, 3, 4];
let doubledArr = arr.map(x => x * 2);

console.log("map()");
console.log(`Original arr: ${arr}`);
console.log(`Filtered arr: ${doubledArr}`);


let slicedArr = arr.slice(1,3);
console.log(`Original arr: ${arr}`);
console.log(`Sliced arr: ${slicedArr}`);


let arr3 = [5,6,7,8];
let concatArr = arr.concat(arr3);
console.log(`Original arr: ${arr}`);
console.log(`concated arr: ${concatArr}`);

let reducedArray = arr.reduce((sum, n) => sum + n, 0);
console.log(`Original arr: ${arr}`);
console.log(`Reduced arr: ${reducedArray}`);

let result = arr.find((x) => x > 2);
console.log(`Result: ${result}`);

let randomArr = [1, 34, 298, 28, 341];
let toSortedArr = randomArr.toSorted((x, y) => x-y);
console.log(`Random Array: ${randomArr}`);
console.log(`toSorted array: ${toSortedArr}`);

let toReversedArr = randomArr.toReversed()
console.log(`random arr: ${randomArr}`);
console.log(`To reversedArray: ${toReversedArr}`);
