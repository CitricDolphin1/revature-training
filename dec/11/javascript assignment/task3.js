const orderJSON = `{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},
  "items": [{"item": "Pen", "price": 20, "qty": 5},
            {"item": "Book", "price": 350, "qty": 2},
            {"item": "Bag", "price": 900, "qty": 1}]}`;

const order = JSON.parse(orderJSON);

console.log("Name:", order.customer.name);
console.log("City:", order.customer.city);

order.items.forEach((item) => {
    console.log(`${item.item} x ${item.qty} = ${item.price * item.qty}`);
})

console.log("Total:", order.items.reduce((total, item) => total + item.price * item.qty, 0));

order.status = "PLACED";
let newOrderJSON = JSON.stringify(order);
console.log(newOrderJSON);