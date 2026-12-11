// --- Function 1: login ---
function login(username) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (!username || username.trim() === "") {
        reject("Username cannot be empty");
      } else {
        resolve({ id: 1, name: username });
      }
    }, 500);
  });
}

// --- Function 2: getCart ---
function getCart(user) {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve([
        { name: "Laptop", price: 999.99, quantity: 1 },
        { name: "Mouse", price: 29.99, quantity: 2 },
        { name: "Keyboard", price: 49.99, quantity: 1 },
      ]);
    }, 500);
  });
}

// --- Function 3: placeOrder ---
function placeOrder(cart) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const itemCount = cart.reduce((sum, item) => sum + item.quantity, 0);
      const total = cart
        .reduce((sum, item) => sum + item.price * item.quantity, 0)
        .toFixed(2);
      resolve(
        `Receipt: ${itemCount} item(s) | Total: $${total}`
      );
    }, 500);
  });
}

// --- Chain execution with valid username ---
console.log("=== Running with valid username ===");
login("alex")
  .then((user) => {
    console.log("Login succeeded:", user);
    return getCart(user);
  })
  .then((cart) => {
    console.log("Cart retrieved:", cart);
    return placeOrder(cart);
  })
  .then((receipt) => {
    console.log("Order placed:", receipt);
  })
  .catch((error) => {
    console.log("Error (skipping remaining steps):", error);
  });

// --- Chain execution with empty username ---
console.log("\n=== Running with empty username ===");
login("")
  .then((user) => {
    console.log("Login succeeded:", user);
    return getCart(user);
  })
  .then((cart) => {
    console.log("Cart retrieved:", cart);
    return placeOrder(cart);
  })
  .then((receipt) => {
    console.log("Order placed:", receipt);
  })
  .catch((error) => {
    console.log("Error (skipping remaining steps):", error);
  });
