interface Product {
    id : number;
    name : string;
    price: number;
    category: string;
}

type ProductKeys = keyof Product;

function displayProductProperty(product : Product, key : ProductKeys) {
    console.log(product[key]);
}

let myProduct : Product = {
    id: 0,
    name: "eggs",
    price: 4,
    category: "food"
}

let idKey : ProductKeys = "id";

displayProductProperty(myProduct, idKey);