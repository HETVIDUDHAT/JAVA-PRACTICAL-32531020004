
public class Question32 {

    static class Inner {
        void display() {
            System.out.println("This is a Static Inner Class.");
        }
    }

    public static void main(String[] args) {

        Question32.Inner obj = new Question32.Inner();

        obj.display();
    }
}
