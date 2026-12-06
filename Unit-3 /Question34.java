
class Outer {

    interface Inner {
        void display();
    }
}

public class Question34 implements Outer.Inner {

    public void display() {
        System.out.println("This is a Nested Interface.");
    }

    public static void main(String[] args) {

        Question34 obj = new Question34();

        obj.display();
    }
}
