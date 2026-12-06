
class Parent {
    void display() {
        System.out.println("This is Parent class method.");
    }
}

public class Question19 extends Parent {

    @Override
    void display() {
        System.out.println("This is Child class method.");
    }

    public static void main(String[] args) {
        Question19 obj = new Question19();

        obj.display();
    }
}
