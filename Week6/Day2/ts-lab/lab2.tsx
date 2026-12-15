export {};

interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

// Create ProductKeys using keyof
type ProductKeys = keyof Product;

// Create product object
const product: Product = { id: 1, name: "Lamp", price: 20, category: "Home"}

// Create displayProductProperty function
function displayProductProperty(product: Product, property: ProductKeys): void {
    console.log(`Product Property: ${property}\nValue: ${product[property]}`);
}

// Call the function
displayProductProperty(product, "name");
console.log();
displayProductProperty(product, "price");