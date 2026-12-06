
import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        int m3 = sc.nextInt();

        if (m1 < 0 || m1 > 100 ||
            m2 < 0 || m2 > 100 ||
            m3 < 0 || m3 > 100) {

            System.out.println("Invalid marks. Enter marks between 0 and 100.");

        } else {
            int total = m1 + m2 + m3;
            double percentage = total / 3.0;

            System.out.println("Total Marks: " + total);
            System.out.println("Percentage: " + percentage);

            if (m1 < 35 || m2 < 35 || m3 < 35) {
                System.out.println("Result: FAIL");
            } else if (percentage >= 75) {
                System.out.println("Result: PASS");
                System.out.println("Grade: A");
            } else if (percentage >= 60) {
                System.out.println("Result: PASS");
                System.out.println("Grade: B");
            } else if (percentage >= 45) {
                System.out.println("Result: PASS");
                System.out.println("Grade: C");
            } else {
                System.out.println("Result: PASS");
                System.out.println("Grade: D");
            }
        }

        sc.close();
    }
}
