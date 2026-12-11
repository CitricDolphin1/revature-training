function checkStock(item, qty) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (qty > 0) {
                resolve(`${qty} ${item}(s) available`);  // ← Pass value to the caller
            } else {
                reject(new Error(`Out of stock: ${item}`));
            }
        }, 1000);
    });
}

checkStock("test", 2).then(result => console.log(result));
console.log("Checking stock...");
