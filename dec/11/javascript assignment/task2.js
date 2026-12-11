function isValidJSON(text) {
    try {
        JSON.parse(text);
    } catch (error) {
        console.log(error.message);
        return false;
    }
    return true;
}

console.log(isValidJSON('{"name": "Asha", "age": 25}'));
console.log(isValidJSON("{'name': 'Asha'}")); //single quotes can not be used
console.log(isValidJSON('{"name": "Asha", "age": 25,}')); //extra comma
console.log(isValidJSON('[1, 2, 3]'));
console.log(isValidJSON('{name: "Asha"}')); //key name not in qutoes