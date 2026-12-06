
interface Animal {
    void sound();
}

public class Question11 implements Animal {

    public void sound() {
        System.out.println("Animal makes a sound.");
    }

    public static void main(String[] args) {
        Question11 obj = new Question11();
        obj.sound();
    }
}
