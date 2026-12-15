export {};

interface Customer {
    id : number,
    name : string,
    email : string,
    password : string
}

type picked = Pick<Customer, "name" | "email">;
type omitted = Omit<Customer, "password">;

let pickedCustomer : picked = {
    name: "David",
    email: "Me@david.com"
}

let password : omitted = {
    id: 0,
    name: "Edward",
    email: "Edward@me.net"
}

console.log(pickedCustomer);
console.log(password);