
public class Question23 {
    public static void main(String[] args) {

        int a = 20;
        int b = 0;

        try {
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception occurred.");
            System.out.println("Cannot divide a number by zero.");
        }
    }
}
