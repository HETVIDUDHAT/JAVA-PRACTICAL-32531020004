
interface Printable {
    void print();
}

public class Question17 implements Printable {

    public void print() {
        System.out.println("Welcome to Java Interface.");
        System.out.println("Interface method implemented successfully.");
    }

    public static void main(String[] args) {
        Question17 obj = new Question17();

        obj.print();
    }
}
