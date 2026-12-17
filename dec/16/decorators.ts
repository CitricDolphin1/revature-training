function EmployeeInfo(constructor : Function) {
    console.log("Employee class decorator has executed.");
    console.log("Class name: " + constructor.name);
    console.log("Employee class has been registered.");
}

function ExecutionLogger(originalMethod: any, context: ClassMethodDecoratorContext) {
    return function(this: any, ...args: any[]){
        console.log("executionLogger executed");
        console.log(context.name);
        console.log("Arguments recieved: " + args.length);
        console.log("Args: " + args);
        const result = originalMethod.call(this, ...args); //.call executed the method that originalMethod references, with args as the arguments
        return result;
    }
}1

@EmployeeInfo //This decorator causes the named function (EmployeeInfo here) to execute when the class is registered.
class Employee {
    id: number;
    name: string;
    department: string;
    constructor(id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    @ExecutionLogger //ExecutionLogger will now be executed whenever displayDetails is called.
    displayDetails() {
        console.log(`ID: ${this.id} | NAME: ${this.name} | DEPARTMENT: ${this.department}`);
    }

    @ExecutionLogger
    changeDepartment(newDept : string) {
        this.department = newDept;
    }
}

const emp1 : Employee = new Employee(272, "Alice", "Accounting");
emp1.displayDetails();
emp1.changeDepartment("Administration");