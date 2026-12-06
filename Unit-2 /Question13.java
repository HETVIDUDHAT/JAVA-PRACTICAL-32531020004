
class Animal {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

public class Question13 extends Animal {

    void bark() {
        System.out.println("Dog is barking.");
    }

    public static void main(String[] args) {
        Question13 obj = new Question13();

        obj.eat();
        obj.bark();
    }
}
