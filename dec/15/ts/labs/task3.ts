export {};

interface Book {
    id : number;
    title : String;
    author : String;
    price: number;
}

type UpdateBook = Partial<Book>;

let myBook : Book = {
    id: 52,
    title: "awesome book",
    author: "mr cool",
    price: 5
}

let updated : UpdateBook = {price: 8};

console.log({...myBook, ...updated});