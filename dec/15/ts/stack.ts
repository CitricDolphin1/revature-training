class Stack<T> {
    contents : T[] = [];

    constructor(initValue : T) {
        this.contents.push(initValue);
    }

    push(item : T) {
        this.contents.push(item);
    }

    pop() {
        return this.contents.pop();
    }

    display() {
        this.contents.forEach(element => {
            console.log(element);
        });
    }
}

let numbers = new Stack(1);
numbers.push(3);
numbers.push(5);
numbers.push(7);

let strings = new Stack("one");
strings.push("three");
strings.push("five");
strings.push("seven");

numbers.display();
strings.display();

let popped = numbers.pop();

console.log("Popped:", popped);
numbers.display();