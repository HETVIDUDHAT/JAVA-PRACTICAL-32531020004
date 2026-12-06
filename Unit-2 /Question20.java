
abstract class Bank {
    abstract void interest();
}

public class Question20 extends Bank {

    @Override
    void interest() {
        System.out.println("Bank interest rate is 5%.");
    }

    public static void main(String[] args) {
        Question20 obj = new Question20();

        obj.interest();
    }
}
