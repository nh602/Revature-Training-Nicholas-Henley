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

checkStock("pen", 5)
  .then(console.log)
  .catch(console.error)
  .finally(() => console.log("Stock check complete"));

checkStock("book", 2)
  .then(console.log)
  .catch(console.error)
  .finally(() => console.log("Stock check complete"));

checkStock("bag", 1)
  .then(console.log)
  .catch(console.error)
  .finally(() => console.log("Stock check complete"));

// All three promises start immediately and their timers finish after one second.
// Each .then/.catch runs when its own promise settles, then its .finally runs.
// The completion messages therefore appear after the corresponding result,
// and the order among the three is determined by timer scheduling.
