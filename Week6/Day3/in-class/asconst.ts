/* widened to string */
let applicationStatus = "ACTIVE";
console.log(typeof applicationStatus);

applicationStatus = "DENIED";
console.log(applicationStatus);

const env = "prod";
console.log(`env: val->${env} type->${typeof env}`);

/*
as const
*/

const config = {
    env: "prod",
    retry: 3
} as const;

console.log(typeof config);
console.log(config);

// Doesnt work bc `as const` makes properties read only
// config.env = "dev";


console.log(typeof config.env);

