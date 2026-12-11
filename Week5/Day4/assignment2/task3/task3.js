const orderJSON =
  '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},' +
  '"items": [{"item": "Pen", "price": 20, "qty": 5},' +
  '{"item": "Book", "price": 350, "qty": 2},' +
  '{"item": "Bag", "price": 900, "qty": 1}]}';

const order = JSON.parse(orderJSON);

console.log(order.customer.name, order.customer.city);

const itemLines = order.items.map(
  ({ item, price, qty }) => `${item} × ${qty} = ₹${price * qty}`,
);
itemLines.forEach((line) => console.log(line));

const total = order.items.reduce(
  (sum, { price, qty }) => sum + price * qty,
  0,
);
console.log("Order total:", total);

order.status = "PLACED";
console.log(JSON.stringify(order, null, 2));
