function login(username) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (username.trim()) {
        resolve({ id: 1, name: username });
      } else {
        reject(new Error("Username is required"));
      }
    }, 500);
  });
}

function getCart(user) {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve([
        { item: "Pen", price: 20, qty: 2 },
        { item: "Book", price: 350, qty: 1 },
      ]);
    }, 500);
  });
}

function placeOrder(cart) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const total = cart.reduce(
        (sum, { price, qty }) => sum + price * qty,
        0,
      );
      resolve(`Receipt: ${cart.length} items, total ₹${total}`);
    }, 500);
  });
}

function runCheckout(username) {
  return login(username)
    .then((user) => {
      console.log("Logged in:", user);
      return getCart(user);
    })
    .then((cart) => {
      console.log("Cart:", cart);
      return placeOrder(cart);
    })
    .then((receipt) => console.log(receipt))
    .catch((error) => console.error(error.message));
}

runCheckout("Ravi");
runCheckout("");

// When login rejects for the empty username, the catch handles the error.
// The later .then() handlers are skipped, so getCart and placeOrder do not run.
