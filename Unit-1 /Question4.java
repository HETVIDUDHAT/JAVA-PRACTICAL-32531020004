
public class Question4 {
    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Please enter two numbers.");
            return;
        }

        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b != 0) {
            System.out.println("Division: " + (a / b));
            System.out.println("Modulus: " + (a % b));
        } else {
            System.out.println("Division is not possible by zero.");
            System.out.println("Modulus is not possible by zero.");
        }
    }
}
