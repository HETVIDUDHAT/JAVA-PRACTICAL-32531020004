import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int marks1, marks2, marks3;

    Student() {
        name = "Unknown";
        rollNo = 0;
        marks1 = marks2 = marks3 = 0;
    }

    Student(String name, int rollNo, int marks1, int marks2, int marks3) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    static void displayCollegeName() {
        System.out.println("College: Marwadi University");
    }

    int calculateTotal() {
        return marks1 + marks2 + marks3;
    }

    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    void displayResult() {
        System.out.println("\n----- Student Result -----");
        System.out.println("Name       : " + name);
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage : " + calculatePercentage() + "%");

        if (calculatePercentage() >= 40) {
            System.out.println("Result     : PASS");
        } else {
            System.out.println("Result     : FAIL");
        }
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student.displayCollegeName();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter marks of Subject 1: ");
        int marks1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        int marks2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        int marks3 = sc.nextInt();

        Student s = new Student(name, rollNo, marks1, marks2, marks3);

        s.displayResult();

        sc.close();
    }
}
