# MongoDB Online Store – Commands and Output

Commands run against the `shop` database via `mongosh`, after dropping the database for a clean start. Output is verbatim.


## Setup

### Reset: drop the shop database

```js
db.dropDatabase()
```

Output:

```
{ ok: 1, dropped: 'shop' }
```

### Create products collection with validation

```js
db.createCollection("products", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["productId", "name", "category", "price", "stock"],
      properties: {
        productId: { bsonType: "string", pattern: "^P[0-9]{3}$" },
        category:  { enum: ["Electronics", "Kitchen", "Sports", "Home"] },
        price:     { bsonType: "number", minimum: 0 },
        stock:     { bsonType: "number", minimum: 0 }
      }
    }
  }
})
```

Output:

```
{ ok: 1 }
```

### Create orders collection

```js
db.createCollection("orders")
```

Output:

```
{ ok: 1 }
```

### Insert products

```js
db.products.insertMany([
  { productId: "P101", name: "Wireless Mouse", category: "Electronics", brand: "TechNova", price: 25.99, stock: 150, tags: ["wireless", "computer"], rating: 4.5, onSale: true },
  { productId: "P102", name: "Mechanical Keyboard", category: "Electronics", brand: "KeyPro", price: 89.99, stock: 60, tags: ["computer", "gaming"], rating: 4.7, onSale: false },
  { productId: "P103", name: "Coffee Maker", category: "Kitchen", brand: "BrewMaster", price: 49.99, stock: 35, tags: ["coffee", "appliance"], rating: 4.2, onSale: true },
  { productId: "P104", name: "Running Shoes", category: "Sports", brand: "StrideX", price: 120.00, stock: 0, tags: ["shoes", "outdoor"], rating: 4.6, onSale: false },
  { productId: "P105", name: "Yoga Mat", category: "Sports", brand: "ZenFit", price: 19.99, stock: 200, tags: ["fitness"], rating: 4.1 },
  { productId: "P106", name: "Blender", category: "Kitchen", brand: "MixMaster", price: 34.50, stock: 20, tags: ["appliance", "smoothie"], rating: 3.9, onSale: false },
  { productId: "P107", name: "USB-C Charger", category: "Electronics", brand: "VoltEdge", price: 15.99, stock: 300, tags: ["charger", "phone"], rating: 4.4, onSale: true },
  { productId: "P108", name: "Water Bottle", category: "Sports", brand: "AquaPeak", price: 12.99, stock: 80, tags: ["outdoor", "fitness"], rating: 4.8, onSale: true }
])
```

Output:

```
{
  acknowledged: true,
  insertedIds: {
    '0': ObjectId('6b1339a63cf5442f41ed113d'),
    '1': ObjectId('6b1339a63cf5442f41ed113e'),
    '2': ObjectId('6b1339a63cf5442f41ed113f'),
    '3': ObjectId('6b1339a63cf5442f41ed1140'),
    '4': ObjectId('6b1339a63cf5442f41ed1141'),
    '5': ObjectId('6b1339a63cf5442f41ed1142'),
    '6': ObjectId('6b1339a63cf5442f41ed1143'),
    '7': ObjectId('6b1339a63cf5442f41ed1144')
  }
}
```

### Insert orders

```js
db.orders.insertMany([
  { orderId: "O1001", customer: { name: "John Smith", email: "john.smith@example.com" }, shippingAddress: { street: "350 5th Ave", city: "New York", state: "NY", zip: "10118" }, productId: "P101", quantity: 2, total: 51.98, status: "Delivered", paymentMethod: "Credit Card" },
  { orderId: "O1002", customer: { name: "Emily Johnson", email: "emily.j@example.com" }, shippingAddress: { street: "200 N Spring St", city: "Los Angeles", state: "CA", zip: "90012" }, productId: "P103", quantity: 1, total: 49.99, status: "Shipped", paymentMethod: "PayPal" },
  { orderId: "O1003", customer: { name: "Michael Brown", email: "m.brown@example.com" }, shippingAddress: { street: "233 S Wacker Dr", city: "Chicago", state: "IL", zip: "60606" }, productId: "P102", quantity: 1, total: 89.99, status: "Pending", paymentMethod: "Credit Card" },
  { orderId: "O1004", customer: { name: "Sarah Davis", email: "sarah.d@example.com" }, shippingAddress: { street: "901 Bagby St", city: "Houston", state: "TX", zip: "77002" }, productId: "P105", quantity: 3, total: 59.97, status: "Delivered", paymentMethod: "Debit Card" },
  { orderId: "O1005", customer: { name: "David Wilson", email: "d.wilson@example.com" }, shippingAddress: { street: "400 Broad St", city: "Seattle", state: "WA", zip: "98109" }, productId: "P107", quantity: 4, total: 63.96, status: "Cancelled", paymentMethod: "Credit Card" },
  { orderId: "O1006", customer: { name: "Jessica Miller", email: "jess.m@example.com" }, shippingAddress: { street: "1100 Congress Ave", city: "Austin", state: "TX", zip: "78701" }, productId: "P108", quantity: 2, total: 25.98, status: "Delivered", paymentMethod: "PayPal" },
  { orderId: "O1007", customer: { name: "Daniel Garcia", email: "dan.garcia@example.com" }, shippingAddress: { street: "3251 S Miami Ave", city: "Miami", state: "FL", zip: "33129" }, productId: "P106", quantity: 1, total: 34.50, status: "Shipped", paymentMethod: "Debit Card" },
  { orderId: "O1008", customer: { name: "Ashley Martinez", email: "ashley.m@example.com" }, shippingAddress: { street: "1 Dr Carlton B Goodlett Pl", city: "San Francisco", state: "CA", zip: "94102" }, productId: "P101", quantity: 1, total: 25.99, status: "Pending", paymentMethod: "PayPal" },
  { orderId: "O1009", customer: { name: "James Anderson", email: "j.anderson@example.com" }, shippingAddress: { street: "1 City Hall Sq", city: "Boston", state: "MA", zip: "02201" }, productId: "P102", quantity: 2, total: 179.98, status: "Delivered", paymentMethod: "Credit Card" },
  { orderId: "O1010", customer: { name: "Olivia Taylor", email: "olivia.t@example.com" }, shippingAddress: { street: "1437 Bannock St", city: "Denver", state: "CO", zip: "80202" }, productId: "P103", quantity: 2, total: 99.98, status: "Shipped", paymentMethod: "Credit Card" }
])
```

Output:

```
{
  acknowledged: true,
  insertedIds: {
    '0': ObjectId('6b1339a6dbebc9696efbfb10'),
    '1': ObjectId('6b1339a6dbebc9696efbfb11'),
    '2': ObjectId('6b1339a6dbebc9696efbfb12'),
    '3': ObjectId('6b1339a6dbebc9696efbfb13'),
    '4': ObjectId('6b1339a6dbebc9696efbfb14'),
    '5': ObjectId('6b1339a6dbebc9696efbfb15'),
    '6': ObjectId('6b1339a6dbebc9696efbfb16'),
    '7': ObjectId('6b1339a6dbebc9696efbfb17'),
    '8': ObjectId('6b1339a6dbebc9696efbfb18'),
    '9': ObjectId('6b1339a6dbebc9696efbfb19')
  }
}
```

### Count products

```js
db.products.countDocuments()
```

Output:

```
8
```

### Count orders

```js
db.orders.countDocuments()
```

Output:

```
10
```


## Section A

### Electronics buyer: every product in Electronics

```js
db.products.find({ category: "Electronics" })
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed113d'),
    productId: 'P101',
    name: 'Wireless Mouse',
    category: 'Electronics',
    brand: 'TechNova',
    price: 25.99,
    stock: 150,
    tags: [ 'wireless', 'computer' ],
    rating: 4.5,
    onSale: true
  },
  {
    _id: ObjectId('6b1339a63cf5442f41ed113e'),
    productId: 'P102',
    name: 'Mechanical Keyboard',
    category: 'Electronics',
    brand: 'KeyPro',
    price: 89.99,
    stock: 60,
    tags: [ 'computer', 'gaming' ],
    rating: 4.7,
    onSale: false
  },
  {
    _id: ObjectId('6b1339a63cf5442f41ed1143'),
    productId: 'P107',
    name: 'USB-C Charger',
    category: 'Electronics',
    brand: 'VoltEdge',
    price: 15.99,
    stock: 300,
    tags: [ 'charger', 'phone' ],
    rating: 4.4,
    onSale: true
  }
]
```

### Customer support: Yoga Mat full details

```js
db.products.find({ name: "Yoga Mat"})
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed1141'),
    productId: 'P105',
    name: 'Yoga Mat',
    category: 'Sports',
    brand: 'ZenFit',
    price: 19.99,
    stock: 200,
    tags: [ 'fitness' ],
    rating: 4.1
  }
]
```

### Marketing: name and price only, no _id

```js
db.products.find({}, { _id: 0, name: 1, price: 1 })
```

Output:

```
[
  { name: 'Wireless Mouse', price: 25.99 },
  { name: 'Mechanical Keyboard', price: 89.99 },
  { name: 'Coffee Maker', price: 49.99 },
  { name: 'Running Shoes', price: 120 },
  { name: 'Yoga Mat', price: 19.99 },
  { name: 'Blender', price: 34.5 },
  { name: 'USB-C Charger', price: 15.99 },
  { name: 'Water Bottle', price: 12.99 }
]
```

### Finance: products priced above $50

```js
db.products.find({ price: { $gt: 50 }})
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed113e'),
    productId: 'P102',
    name: 'Mechanical Keyboard',
    category: 'Electronics',
    brand: 'KeyPro',
    price: 89.99,
    stock: 60,
    tags: [ 'computer', 'gaming' ],
    rating: 4.7,
    onSale: false
  },
  {
    _id: ObjectId('6b1339a63cf5442f41ed1140'),
    productId: 'P104',
    name: 'Running Shoes',
    category: 'Sports',
    brand: 'StrideX',
    price: 120,
    stock: 0,
    tags: [ 'shoes', 'outdoor' ],
    rating: 4.6,
    onSale: false
  }
]
```

### Warehouse: fewer than 50 in stock

```js
db.products.find({ stock: { $lt: 50 }})
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed113f'),
    productId: 'P103',
    name: 'Coffee Maker',
    category: 'Kitchen',
    brand: 'BrewMaster',
    price: 49.99,
    stock: 35,
    tags: [ 'coffee', 'appliance' ],
    rating: 4.2,
    onSale: true
  },
  {
    _id: ObjectId('6b1339a63cf5442f41ed1140'),
    productId: 'P104',
    name: 'Running Shoes',
    category: 'Sports',
    brand: 'StrideX',
    price: 120,
    stock: 0,
    tags: [ 'shoes', 'outdoor' ],
    rating: 4.6,
    onSale: false
  },
  {
    _id: ObjectId('6b1339a63cf5442f41ed1142'),
    productId: 'P106',
    name: 'Blender',
    category: 'Kitchen',
    brand: 'MixMaster',
    price: 34.5,
    stock: 20,
    tags: [ 'appliance', 'smoothie' ],
    rating: 3.9,
    onSale: false
  }
]
```

### Kitchen products under $40

```js
db.products.find({ category: "Kitchen", price: { $lt: 40 }})
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed1142'),
    productId: 'P106',
    name: 'Blender',
    category: 'Kitchen',
    brand: 'MixMaster',
    price: 34.5,
    stock: 20,
    tags: [ 'appliance', 'smoothie' ],
    rating: 3.9,
    onSale: false
  }
]
```


## Section B

### West Coast: orders shipped to CA

```js
db.orders.find({"shippingAddress.state": "CA"})
```

Output:

```
[
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb11'),
    orderId: 'O1002',
    customer: { name: 'Emily Johnson', email: 'emily.j@example.com' },
    shippingAddress: {
      street: '200 N Spring St',
      city: 'Los Angeles',
      state: 'CA',
      zip: '90012'
    },
    productId: 'P103',
    quantity: 1,
    total: 49.99,
    status: 'Shipped',
    paymentMethod: 'PayPal'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb17'),
    orderId: 'O1008',
    customer: { name: 'Ashley Martinez', email: 'ashley.m@example.com' },
    shippingAddress: {
      street: '1 Dr Carlton B Goodlett Pl',
      city: 'San Francisco',
      state: 'CA',
      zip: '94102'
    },
    productId: 'P101',
    quantity: 1,
    total: 25.99,
    status: 'Pending',
    paymentMethod: 'PayPal'
  }
]
```

### Delivered orders

```js
db.orders.find({ status: "Delivered" })
```

Output:

```
[
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb10'),
    orderId: 'O1001',
    customer: { name: 'John Smith', email: 'john.smith@example.com' },
    shippingAddress: {
      street: '350 5th Ave',
      city: 'New York',
      state: 'NY',
      zip: '10118'
    },
    productId: 'P101',
    quantity: 2,
    total: 51.98,
    status: 'Delivered',
    paymentMethod: 'Credit Card'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb13'),
    orderId: 'O1004',
    customer: { name: 'Sarah Davis', email: 'sarah.d@example.com' },
    shippingAddress: {
      street: '901 Bagby St',
      city: 'Houston',
      state: 'TX',
      zip: '77002'
    },
    productId: 'P105',
    quantity: 3,
    total: 59.97,
    status: 'Delivered',
    paymentMethod: 'Debit Card'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb15'),
    orderId: 'O1006',
    customer: { name: 'Jessica Miller', email: 'jess.m@example.com' },
    shippingAddress: {
      street: '1100 Congress Ave',
      city: 'Austin',
      state: 'TX',
      zip: '78701'
    },
    productId: 'P108',
    quantity: 2,
    total: 25.98,
    status: 'Delivered',
    paymentMethod: 'PayPal'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb18'),
    orderId: 'O1009',
    customer: { name: 'James Anderson', email: 'j.anderson@example.com' },
    shippingAddress: {
      street: '1 City Hall Sq',
      city: 'Boston',
      state: 'MA',
      zip: '02201'
    },
    productId: 'P102',
    quantity: 2,
    total: 179.98,
    status: 'Delivered',
    paymentMethod: 'Credit Card'
  }
]
```

### PayPal orders

```js
db.orders.find({ paymentMethod: "PayPal" })
```

Output:

```
[
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb11'),
    orderId: 'O1002',
    customer: { name: 'Emily Johnson', email: 'emily.j@example.com' },
    shippingAddress: {
      street: '200 N Spring St',
      city: 'Los Angeles',
      state: 'CA',
      zip: '90012'
    },
    productId: 'P103',
    quantity: 1,
    total: 49.99,
    status: 'Shipped',
    paymentMethod: 'PayPal'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb15'),
    orderId: 'O1006',
    customer: { name: 'Jessica Miller', email: 'jess.m@example.com' },
    shippingAddress: {
      street: '1100 Congress Ave',
      city: 'Austin',
      state: 'TX',
      zip: '78701'
    },
    productId: 'P108',
    quantity: 2,
    total: 25.98,
    status: 'Delivered',
    paymentMethod: 'PayPal'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb17'),
    orderId: 'O1008',
    customer: { name: 'Ashley Martinez', email: 'ashley.m@example.com' },
    shippingAddress: {
      street: '1 Dr Carlton B Goodlett Pl',
      city: 'San Francisco',
      state: 'CA',
      zip: '94102'
    },
    productId: 'P101',
    quantity: 1,
    total: 25.99,
    status: 'Pending',
    paymentMethod: 'PayPal'
  }
]
```

### Orders to TX or FL

```js
db.orders.find({ "shippingAddress.state": { $in: [ "TX", "FL" ] }})
```

Output:

```
[
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb13'),
    orderId: 'O1004',
    customer: { name: 'Sarah Davis', email: 'sarah.d@example.com' },
    shippingAddress: {
      street: '901 Bagby St',
      city: 'Houston',
      state: 'TX',
      zip: '77002'
    },
    productId: 'P105',
    quantity: 3,
    total: 59.97,
    status: 'Delivered',
    paymentMethod: 'Debit Card'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb15'),
    orderId: 'O1006',
    customer: { name: 'Jessica Miller', email: 'jess.m@example.com' },
    shippingAddress: {
      street: '1100 Congress Ave',
      city: 'Austin',
      state: 'TX',
      zip: '78701'
    },
    productId: 'P108',
    quantity: 2,
    total: 25.98,
    status: 'Delivered',
    paymentMethod: 'PayPal'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb16'),
    orderId: 'O1007',
    customer: { name: 'Daniel Garcia', email: 'dan.garcia@example.com' },
    shippingAddress: {
      street: '3251 S Miami Ave',
      city: 'Miami',
      state: 'FL',
      zip: '33129'
    },
    productId: 'P106',
    quantity: 1,
    total: 34.5,
    status: 'Shipped',
    paymentMethod: 'Debit Card'
  }
]
```

### Pending orders or total over $100

```js
db.orders.find({ $or: [ { status: "Pending"}, { total: { $gt: 100 }} ] })
```

Output:

```
[
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb12'),
    orderId: 'O1003',
    customer: { name: 'Michael Brown', email: 'm.brown@example.com' },
    shippingAddress: {
      street: '233 S Wacker Dr',
      city: 'Chicago',
      state: 'IL',
      zip: '60606'
    },
    productId: 'P102',
    quantity: 1,
    total: 89.99,
    status: 'Pending',
    paymentMethod: 'Credit Card'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb17'),
    orderId: 'O1008',
    customer: { name: 'Ashley Martinez', email: 'ashley.m@example.com' },
    shippingAddress: {
      street: '1 Dr Carlton B Goodlett Pl',
      city: 'San Francisco',
      state: 'CA',
      zip: '94102'
    },
    productId: 'P101',
    quantity: 1,
    total: 25.99,
    status: 'Pending',
    paymentMethod: 'PayPal'
  },
  {
    _id: ObjectId('6b1339a6dbebc9696efbfb18'),
    orderId: 'O1009',
    customer: { name: 'James Anderson', email: 'j.anderson@example.com' },
    shippingAddress: {
      street: '1 City Hall Sq',
      city: 'Boston',
      state: 'MA',
      zip: '02201'
    },
    productId: 'P102',
    quantity: 2,
    total: 179.98,
    status: 'Delivered',
    paymentMethod: 'Credit Card'
  }
]
```

### Orders with quantity > 2 (count)

```js
db.orders.find({ quantity: { $gt: 2 } }).count()
```

Output:

```
2
```


## Section C

### Products tagged outdoor

```js
db.products.find({ tags: "outdoor" })
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed1140'),
    productId: 'P104',
    name: 'Running Shoes',
    category: 'Sports',
    brand: 'StrideX',
    price: 120,
    stock: 0,
    tags: [ 'shoes', 'outdoor' ],
    rating: 4.6,
    onSale: false
  },
  {
    _id: ObjectId('6b1339a63cf5442f41ed1144'),
    productId: 'P108',
    name: 'Water Bottle',
    category: 'Sports',
    brand: 'AquaPeak',
    price: 12.99,
    stock: 80,
    tags: [ 'outdoor', 'fitness' ],
    rating: 4.8,
    onSale: true
  }
]
```

### Tagged both coffee and appliance

```js
db.products.find({ tags: { $all: ["coffee", "appliance"] } })
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed113f'),
    productId: 'P103',
    name: 'Coffee Maker',
    category: 'Kitchen',
    brand: 'BrewMaster',
    price: 49.99,
    stock: 35,
    tags: [ 'coffee', 'appliance' ],
    rating: 4.2,
    onSale: true
  }
]
```

### Most expensive product

```js
db.products.find().sort({ price: -1 }).limit(1)
```

Output:

```
[
  {
    _id: ObjectId('6b1339a63cf5442f41ed1140'),
    productId: 'P104',
    name: 'Running Shoes',
    category: 'Sports',
    brand: 'StrideX',
    price: 120,
    stock: 0,
    tags: [ 'shoes', 'outdoor' ],
    rating: 4.6,
    onSale: false
  }
]
```

### Distinct shipped-to states

```js
db.orders.distinct("shippingAddress.state")
```

Output:

```
[
  'CA', 'CO', 'FL',
  'IL', 'MA', 'NY',
  'TX', 'WA'
]
```


## Section D

### Insert Desk Lamp

```js
db.products.insert({ productId: "P120", category: "Home", brand: "BrightLite", price: 29.99, stock: 40, tags: ["Lighting"], rating: 4.3, onSale: false, name: "Desk Lamp"})
```

Output:

```
DeprecationWarning: Collection.insert() is deprecated. Use insertOne, insertMany, or bulkWrite.
{
  acknowledged: true,
  insertedIds: { '0': ObjectId('6b1339acf941c4d2ccbf41ac') }
}
```

### Price drop to $24.99

```js
db.products.update({ name: "Desk Lamp"}, { $set: { onSale: true, price: 24.99}})
```

Output:

```
DeprecationWarning: Collection.update() is deprecated. Use updateOne, updateMany, or bulkWrite.
{
  acknowledged: true,
  insertedId: null,
  matchedCount: 1,
  modifiedCount: 1,
  upsertedCount: 0
}
```

### Add tag office

```js
db.products.update({name: "Desk Lamp"},{ $push: { tags: "office" }})
```

Output:

```
DeprecationWarning: Collection.update() is deprecated. Use updateOne, updateMany, or bulkWrite.
{
  acknowledged: true,
  insertedId: null,
  matchedCount: 1,
  modifiedCount: 1,
  upsertedCount: 0
}
```

### Reduce Desk Lamp stock by 5 (as written: increments `quantity`)

```js
db.products.update( {name: "Desk Lamp"}, { $inc: { quantity: -5 }})
```

Output:

```
DeprecationWarning: Collection.update() is deprecated. Use updateOne, updateMany, or bulkWrite.
{
  acknowledged: true,
  insertedId: null,
  matchedCount: 1,
  modifiedCount: 1,
  upsertedCount: 0
}
```

### Count products before delete

```js
db.products.count()
```

Output:

```
DeprecationWarning: Collection.count() is deprecated. Use countDocuments or estimatedDocumentCount.
9
```

### Remove the Desk Lamp

```js
db.products.deleteOne({ name: "Desk Lamp" })
```

Output:

```
{ acknowledged: true, deletedCount: 1 }
```

### Count products after delete

```js
db.products.countDocuments()
```

Output:

```
8
```

### Free shipping for all Sports products

```js
db.products.updateMany({ category: "Sports" }, { $set: { freeShipping: true } })
```

Output:

```
{
  acknowledged: true,
  insertedId: null,
  matchedCount: 3,
  modifiedCount: 3,
  upsertedCount: 0
}
```

### Data quality: insert P121 with price -5

```js
db.products.insert({ productId: "P121", category: "Electronics", name: "Phone Case", price: -5, stock: 10 })
```

Output:

```
DeprecationWarning: Collection.insert() is deprecated. Use insertOne, insertMany, or bulkWrite.
MongoBulkWriteError: Document failed validation
```


## Section E

### Electronics count

```js
db.products.find({ category: "Electronics" }).count()
```

Output:

```
3
```

### Products by rating, high to low

```js
db.products.find({},{ name: 1, rating: 1, _id: 0}).sort({ rating: -1 })
```

Output:

```
[
  { name: 'Water Bottle', rating: 4.8 },
  { name: 'Mechanical Keyboard', rating: 4.7 },
  { name: 'Running Shoes', rating: 4.6 },
  { name: 'Wireless Mouse', rating: 4.5 },
  { name: 'USB-C Charger', rating: 4.4 },
  { name: 'Coffee Maker', rating: 4.2 },
  { name: 'Yoga Mat', rating: 4.1 },
  { name: 'Blender', rating: 3.9 }
]
```

### 3 cheapest products

```js
db.products.find({}, { name: 1, price: 1, _id: 0}).sort({ price: 1}).limit(3)
```

Output:

```
[
  { name: 'Water Bottle', price: 12.99 },
  { name: 'USB-C Charger', price: 15.99 },
  { name: 'Yoga Mat', price: 19.99 }
]
```

### Orders per status (as written in the file: malformed quote)

```js
db.orders.aggregate([{ $group: { _id: "$status, count: { $sum: 1 }}}])
```

Output:

```
SyntaxError: Unterminated string constant. (2:38)

  1 | db = db.getSiblingDB("shop");
> 2 | db.orders.aggregate([{ $group: { _id: "$status, count: { $sum: 1 }}}])
    |                                       ^
```


## Corrections to commands that were wrong as written

### Orders per status, most common first (corrected quote and added sort)

```js
db.orders.aggregate([{ $group: { _id: "$status", count: { $sum: 1 } } }, { $sort: { count: -1 } }])
```

Output:

```
[
  { _id: 'Delivered', count: 4 },
  { _id: 'Shipped', count: 3 },
  { _id: 'Pending', count: 2 },
  { _id: 'Cancelled', count: 1 }
]
```

### Orders with quantity of 2 or more (corrected `$gte`)

```js
db.orders.countDocuments({ quantity: { $gte: 2 } })
```

Output:

```
6
```

### Desk Lamp stock demo (insert, reduce `stock` by 5, show stock, then remove again)

```js
db.products.insertOne({ productId: "P120", category: "Home", brand: "BrightLite", price: 29.99, stock: 40, tags: ["Lighting"], rating: 4.3, onSale: false, name: "Desk Lamp"});
db.products.updateOne({ name: "Desk Lamp" }, { $inc: { stock: -5 } });
const r = db.products.findOne({ name: "Desk Lamp" }, { _id: 0, name: 1, stock: 1 });
db.products.deleteOne({ name: "Desk Lamp" });
r
```

Output:

```
{ stock: 35, name: 'Desk Lamp' }
```

### Final state: product count

```js
db.products.countDocuments()
```

Output:

```
8
```
