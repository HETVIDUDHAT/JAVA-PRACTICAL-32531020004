package college;

public class Student {
    private String name;
    private int rollNo;

    public Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    public void displayStudent() {
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNo);
    }

    public void showPublicAccess() {
        System.out.println("Public method accessed successfully.");
    }
}
