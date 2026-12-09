function getLargest(a,b,c) {
    let max = 0;
    if (a > max) {
        max = a;
    }
    if (b > max) {
        max = b;
    }
    if (c > max) {
        max = c;
    }
    return max;
}

console.log(getLargest(1,3,5));
console.log(getLargest(32,14,12));
console.log(getLargest(4,55,30));