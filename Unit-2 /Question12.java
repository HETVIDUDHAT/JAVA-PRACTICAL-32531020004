
interface First {
    void display();
}

interface Second extends First {
    void show();
}

public class Question12 implements Second {

    public void display() {
        System.out.println("This is the First Interface.");
    }

    public void show() {
        System.out.println("This is the Second Interface.");
    }

    public static void main(String[] args) {
        Question12 obj = new Question12();

        obj.display();
        obj.show();
    }
}
