/*
PART A: TASK 1
*/

enum Direction {
    Up,
    Down,
    Left,
    Right
}

console.log("1.", Direction.Up, Direction.Down, Direction.Left, Direction.Right);

/*
PART A: TASK 2
*/

enum Priority {
    Low = 1,
    Medium,
    High
}

enum HttpStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500
}

console.log("2.", Priority.Low, Priority.Medium, Priority.High, "|", HttpStatus.NotFound);

/*
PART A: TASK 3
*/

console.log("3.", Direction[2]);
console.log("3. Saved value 3 means:", Priority[3]);

/*
PART A: TASK 4
*/

function isUrgent(p: Priority): boolean {
    if(p >= Priority.High) return true;
    return false;
}

console.log("4.", isUrgent(Priority.Low), isUrgent(Priority.High));

// enums-lab.ts:49:10 - error TS2345: Argument of type '"High"' is not assignable to parameter of type 'Priority'.
// isUrgent("High");


/*
PART B: TASK 5
*/

enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED"
}

let st: OrderStatus = OrderStatus.Pending;
st = OrderStatus.Shipped;
console.log("5.", st);


/*
PART B: TASK 6
*/

function getMessage(s: OrderStatus): string {
    switch(s) {
        case OrderStatus.Pending: return "Your order is being prepared";
        case OrderStatus.Shipped: return "Your order is on the way";
        case OrderStatus.Delivered: return "Your order has arrived";
    }
}

console.log("6.", getMessage(OrderStatus.Shipped));


/*
PART B: TASK 7
*/

console.log("7.", Object.values(OrderStatus));
console.log("7.", JSON.stringify(Object.keys(Direction)));
console.log("7.", Object.keys(Direction).filter(key => isNaN(Number(key))))

/*
PART B: TASK 8
*/

function toOrderStatus(input: string): OrderStatus | undefined {
    return Object.values(OrderStatus).find(status => status === input);
}

console.log("8.", toOrderStatus("DELIVERED"), toOrderStatus("LOST"));

/*
Numeric enum should be used when you have a hierarchy and want to be able to 
compare greater than / less than. String enum is best when you want to easily define
statuses returned from an API or system for simple comparison / reverse mapping uses.
*/