type Status = "PENDING" | "APPROVED" | "REJECTED" | "CANCELLED";

type ActiveStatus = Exclude<Status, "Cancelled">;

let s1: ActiveStatus = "PENDING";
let s2: ActiveStatus = "APPROVED";

//Not allowed cancelled not included in activeStatus
// let status3: ActiveStatus = "CANCELLED";