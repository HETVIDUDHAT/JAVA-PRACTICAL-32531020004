
public class Question31 {

    class Inner {
        void display() {
            System.out.println("This is a Simple Inner Class.");
        }
    }

    public static void main(String[] args) {

        Question31 outer = new Question31();

        Question31.Inner obj = outer.new Inner();

        obj.display();
    }
}
