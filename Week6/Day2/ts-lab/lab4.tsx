interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

type customer_ne = Pick<Customer, 'name'|'email'>;
type customer_public = Omit<Customer, 'password'>;

const c1: customer_ne = { name: 'John Doe', email: 'john.doe@example.com' };
const c2: customer_public = { id: 2, name: 'Jane Smith', email: 'jane.smith@example.com' };

console.log("Customer Contact Information:");
console.log(`Name: ${c1.name}`);
console.log(`Email: ${c1.email}`);

console.log();

console.log("Customer Public Information:");
console.log(`ID: ${c2.id}`);
console.log(`Name: ${c2.name}`);
console.log(`Email: ${c2.email}`);