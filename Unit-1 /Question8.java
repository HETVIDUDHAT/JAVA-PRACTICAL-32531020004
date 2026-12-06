
public class Question8 {
    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Please enter a number.");
            return;
        }

        int number = Integer.parseInt(args[0]);

        if (number % 2 == 0) {
            System.out.println(number + " is an EVEN number.");
        } else {
            System.out.println(number + " is an ODD number.");
        }
    }
}
