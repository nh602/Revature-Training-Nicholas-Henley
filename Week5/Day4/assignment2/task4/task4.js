const stock = { pen: 10, book: 3, bag: 0 };

function checkStock(item, qty) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (stock[item] >= qty) {
        resolve(`${qty} ${item}(s) available`);
      } else {
        reject(new Error(`Out of stock: ${item}`));
      }
    }, 1000);
  });
}

console.log("Checking stock...");

for (let item in stock) {
    checkStock(item, stock[item])
        .then((res) => console.log(res))
        .catch((err) => console.log(err))
        .finally(() => console.log("Stock Check Complete")); 
}

// All three promises start immediately and their timers finish after one second.
// Each .then/.catch runs when its own promise settles, then its .finally runs.
// The completion messages therefore appear after the corresponding result,
// and the order among the three is determined by timer scheduling.
