const product = {
  id: 101,
  name: "Notebook",
  price: 75,
  inStock: true,
  tags: ["stationery", "school"],
  createdOn: new Date(),
  discount: undefined,
  getLabel() {
    return `${this.name} - ₹${this.price}`;
  },
};

const jsonText = JSON.stringify(product);
console.log(jsonText);

const parsedProduct = JSON.parse(jsonText);
console.log(parsedProduct);

// JSON.stringify() omits the undefined discount and the getLabel() method
// because JSON only supports data properties, not functions or undefined values.
// createdOn is converted to an ISO date string because Date has a toJSON()
// method; JSON.parse() converts that string back to a plain string, not a Date.
