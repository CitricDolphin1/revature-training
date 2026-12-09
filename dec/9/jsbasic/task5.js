function factorial(n) {
    let result = 1;
    for (i = n; i > 0; i--) {
        result = result * i;
    }
    return result;
}

console.log(factorial(4));
console.log(factorial(7));