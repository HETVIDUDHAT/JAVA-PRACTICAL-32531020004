
public class Question33 {

    void display() {

        class LocalInner {
            void show() {
                System.out.println("This is a Local Inner Class.");
            }
        }

        LocalInner obj = new LocalInner();

        obj.show();
    }

    public static void main(String[] args) {

        Question33 obj = new Question33();

        obj.display();
    }
}
