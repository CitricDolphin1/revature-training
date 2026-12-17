interface UserInterface {
    id : number,
    name : string
}

type UserType = {
    id : number,
    name: string
}

const user1 : UserInterface = {id: 1, name: "Alice"};
const user2 : UserType = {id: 2, name: "Bob"};

//interchangeable if they have the same shape
const user3 : UserInterface = user2;
const user4 : UserType = user1;

console.log(user1);
console.log(user2);
console.log(user3);
console.log(user4);

interface Person {
    name: string
}

interface Employee extends Person {
    id: number
}

type PersonT = {
    name: string
}

type EmployeeT = {id : number} & PersonT;

//const emp1 : Employee = {id: 100, name: "Charlie"}
const emp2 : EmployeeT = {id: 102, name: "David"}

console.log(`Interface Object: ${emp1}`);
console.log(`Type Object: ${emp2}`);

// Can we extend an interface with a type?

interface Manager extends PersonT {
    teams : string[]
}
//Yes!

const manager1 : Manager = {name: "Eve", teams : ["Winners", "Losers"]};
console.log(manager1);

//only types can do this, not interfaces
type id = string | number;
const id1 : id = "employeeId const object contents";
console.log(id1);

//here's your enum
type Status = "active" | "inactive" | "banned"
const status1 : Status = "active";
// const status2 : Status = "invalid"; --doesn't work, fails enum constraint

//Tuples -- Fixed order of unnamed properties
type Point = [number, number]; //you can use labels here, but they don't serve any purpose after definition
const centerPoint : Point = [0,0];
console.log(centerPoint[0]);
console.log(centerPoint[1]);
console.log(centerPoint);

//functions can be types! It enforces the signature but not the implementation.
type Greeter = (name: string) => string;

const greet : Greeter = (name : string) => {
    return `"Welcome, ${name}!`;
}
console.log(greet("Frank"));

//Read only interfaces
console.log();

interface Order {
    readonly id : string,
    readonly createdAt : Date,
    status : "pending" | "shipped" | "cancelled",
    notes?: string //If this were not optional, with the ? symbol, then line 88 would error because it demands a notes field
}

const order1 : Order = {
    id: "orderID",
    createdAt: new Date(2026, 12, 16),
    status : "pending"
}

console.log(order1);

// order1.id = "newId"; --not allowed, the property is read only
order1.notes = "Please deliver to side door."
console.log(order1);

//Interface extending a type
interface Settings {
    theme : "light" | "dark",
    fontSize : number
}

const set1 : Settings = {theme: "dark", fontSize: 10};
set1.fontSize = 13; //This is fine, unlike below

function printSetting(setting : Readonly<Settings>) : void {
    // setting.fontSize = 2; --not allowed, it was redfined as readonly in the signature

}