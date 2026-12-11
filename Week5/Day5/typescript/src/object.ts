class person {
    name : string = "";
    age : number  = 0;

    displayDetails() {
        console.log(this.name);
    }
}

let myPerson: person = new person();

myPerson.name = "Alice";
myPerson.age = 30;

console.log(myPerson);

myPerson.name = "Charlie";
myPerson.age = 35;

console.log("Name:", myPerson["name"], "Age:", myPerson["age"]);

myPerson.displayDetails();

let product : {
    productId: number;
    productName: string;
    price: number;
} = {
    productId: 1,
    productName: "Toilet",
    price: 30000
}