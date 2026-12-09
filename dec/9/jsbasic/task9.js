class Student {
    studentName = "";
    rollNo = 0;
    marks = [];
    constructor(newName, newRollNo, newMarks) {
        this.studentName = newName;
        this.rollNo = newRollNo;
        this.marks = newMarks;
    }

    getAverage() {
        let sum = 0;
        this.marks.forEach(mark => sum += mark);
        return sum / this.marks.length;
    }

    printDetails() {
        console.log(`Name: ${this.studentName}`);
        console.log(`Roll Number: ${this.rollNo}`);
        console.log(`Average Marks: ${this.getAverage()}`);
    }
}

let student = new Student("Jim", 17, [50, 60, 70]);
student.printDetails();