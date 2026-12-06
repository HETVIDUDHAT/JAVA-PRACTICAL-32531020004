
class Grandparent {
    void displayGrandparent() {
        System.out.println("This is Grandparent class.");
    }
}

class Parent extends Grandparent {
    void displayParent() {
        System.out.println("This is Parent class.");
    }
}

public class Question14 extends Parent {

    void displayChild() {
        System.out.println("This is Child class.");
    }

    public static void main(String[] args) {
        Question14 obj = new Question14();

        obj.displayGrandparent();
        obj.displayParent();
        obj.displayChild();
    }
}
