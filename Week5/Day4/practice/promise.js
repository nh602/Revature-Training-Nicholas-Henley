let myPromise = new Promise( (resolve, reject) => {
    let payment = true;
    if(payment) {
        resolve("Payment Successful");
    } else {
        reject("Payment Failed");
    }
});

myPromise
    .then((resolve) => {
        console.log(resolve);
    })
    .catch((error) => {
        console.log("Error")
    })
    
console.log("Payment in process");