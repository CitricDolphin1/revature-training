class Employee {
    empName = "";
    id = 0;
    salary = 0.0;
    
    constructor(newName, newId, newSalary) {
        this.empName = newName;
        this.id = newId;
        this.salary = newSalary;
    }

    displayDetails() {
        console.log(`Name: ${this.empName}`);
        console.log(`ID: ${this.id}`);
        console.log(`Salary: ${this.salary}`);
    }
}

class PermanentEmployee extends Employee {
    bonus = 0.0;
    
    constructor(newName, newId, newSalary, newBonus) {
        super(newName, newId, newSalary);
        this.bonus = newBonus;
    }

    displayDetails() {
        super.displayDetails();
        console.log(`Bonus: ${this.bonus}`);
        console.log(`Total Compensation: ${this.bonus + this.salary}`);
    }
}

let emp = new Employee("Alice", 1, 50000.00);
let pEmp = new PermanentEmployee("Bob", 2, 45000.00, 10000.00);

emp.displayDetails();
pEmp.displayDetails();