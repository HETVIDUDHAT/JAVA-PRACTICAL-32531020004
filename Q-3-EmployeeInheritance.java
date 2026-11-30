class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Employee Name : " + name);
        System.out.println("Salary        : " + salary);
    }

    void work() {
        System.out.println("Employee is working.");
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    @Override
    void work() {
        System.out.println("Manager is managing the department.");
    }

    void displayManager() {
        displayEmployee();
        System.out.println("Department    : " + department);
        work();
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    void work() {
        System.out.println("Developer is writing code.");
    }

    void displayDeveloper() {
        displayEmployee();
        System.out.println("Programming Language: " + programmingLanguage);
        work();
    }
}

public class EmployeeInheritance {
    public static void main(String[] args) {

        Manager manager = new Manager(
                "Rahul",
                50000,
                "IT"
        );

        Developer developer = new Developer(
                "Amit",
                45000,
                "Java"
        );

        System.out.println("----- Manager Details -----");
        manager.displayManager();

        System.out.println("\n----- Developer Details -----");
        developer.displayDeveloper();
    }
}
