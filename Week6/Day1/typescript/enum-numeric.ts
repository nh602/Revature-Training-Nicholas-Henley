enum Roles {
    Admin,
    Manager,
    QA,
    Developer,
    User
}

// console.log(Roles.Admin);
// console.log(Roles.Manager);
// console.log(Roles.Developer);

enum HttpStatusCode {
    OK = 200,
    NotFound = 404,
    Server = 500
}

let myRole: Roles = Roles.Developer;

function CanDeploy(role: Roles) {
    return role <= Roles.Manager;
}

console.log(CanDeploy(Roles.Admin));
console.log(CanDeploy(Roles.QA));

console.log(Object.keys(Roles));