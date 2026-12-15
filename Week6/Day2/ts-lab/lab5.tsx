export {};

interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

// Use required
type RequiredVehicle = Required<Vehicle>;

// Use Readonly
type ReadonlyVehicle = Readonly<RequiredVehicle>;

// Create vehicle object
let v: ReadonlyVehicle = {
    id: 1,
    brand: 'Toyota',
    model: 'Corolla'
};

// Attempting to modify the properties will result in a TypeScript error
// v.id = 2; // Error: Cannot assign to 'id' because it is a read-only property.
// v.brand = 'Honda'; // Error: Cannot assign to 'brand' because it is a read-only property.
// v.model = 'Civic'; // Error: Cannot assign to 'model' because it is a read-only property.

console.log("Vehicle ID:", v.id);
console.log("Vehicle Brand:", v.brand);
console.log("Vehicle Model:", v.model);