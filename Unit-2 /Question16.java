
abstract class Shape {
    abstract void area();

    void display() {
        System.out.println("Calculating area of shape.");
    }
}

public class Question16 extends Shape {

    void area() {
        int length = 10;
        int breadth = 5;

        int result = length * breadth;

        System.out.println("Area of Rectangle: " + result);
    }

    public static void main(String[] args) {
        Question16 obj = new Question16();

        obj.display();
        obj.area();
    }
}
