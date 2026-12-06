
import java.io.IOException;

public class Question27 {

    static void display() throws IOException {
        throw new IOException("This is an IOException.");
    }

    public static void main(String[] args) {

        try {
            display();
        }
        catch (IOException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
