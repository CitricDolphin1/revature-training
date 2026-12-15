export {};

let person: [string, number] = ["Alice",20];

//destructuring of tuple
const [name, age] = person;

console.log(typeof person);
console.log(name.toUpperCase);
console.log(age);

person = ["Bob", 21];

console.log(person);

type Point = readonly [x: number, y: number];
let origin : Point = [0,0];
console.log(origin);
origin = [1,1];