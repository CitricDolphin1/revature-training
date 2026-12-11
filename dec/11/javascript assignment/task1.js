class product {
    id = 0;
    name = "Eggs";
    price = 3.00;
    inStock = true;
    createdOn = new Date();
    discount;

    getLabel() {
        return `ID: ${this.id} | Name: ${this.name} | Price: ${this.price}`
    }
}

let myProduct = new product();
console.log(myProduct.getLabel());
console.log(myProduct);

let productJson = JSON.stringify(myProduct); //In converting to JSON, all methods are lost, and undefined values are not included
let result = JSON.parse(productJson);

console.log(result);
console.log(result.getLabel()); //Because the method was lost in the JSON conversion, this will cause an error