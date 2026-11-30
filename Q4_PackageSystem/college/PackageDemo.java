import college.Student;

public class PackageDemo {
    public static void main(String[] args) {

        Student student = new Student("Hetvi", 101);

        System.out.println("----- Student Details -----");
        student.displayStudent();

        System.out.println("\nAccess Specifier Demonstration:");
        student.showPublicAccess();
    }
}
