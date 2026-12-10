function addition(a, b) {
    return a + b;
}
function subtraction(a, b) {
    return a - b;
}
function division(a, b) {
    return a / b;
}
function multiplication(a, b) {
    return a * b;
}

function calculate(a, b, operator) {
    return operator(a,b);
}

console.log(calculate(4,5,addition));
console.log(calculate(10,3,subtraction));
console.log(calculate(7,8,multiplication));
console.log(calculate(32,2,division));