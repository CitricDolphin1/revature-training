function getGrade(score) {
    if (score >= 90) {
        return 'A';
    } else if (score >= 75) {
        return 'B';
    } else if (score >= 50) {
        return 'C';
    } else {
        return 'Fail';
    }
}

console.log(getGrade(90));
console.log(getGrade(75));
console.log(getGrade(66));
console.log(getGrade(49));