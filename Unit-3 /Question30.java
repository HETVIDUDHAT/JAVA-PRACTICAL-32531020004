
public class Question30 {

    public static void main(String[] args) {

        try {
            try {
                int result = 10 / 0;
            }
            catch (ArithmeticException e) {
                throw new RuntimeException(
                    "Exception occurred during calculation.", e
                );
            }
        }
        catch (RuntimeException e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
