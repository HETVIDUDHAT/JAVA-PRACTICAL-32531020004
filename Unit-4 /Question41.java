
class MyThread extends Thread {

    public void run() {
        System.out.println("Thread Name: " + getName());
        System.out.println("Thread Priority: " + getPriority());
    }
}

public class Question41 {
    public static void main(String[] args) {

        MyThread t = new MyThread();

        t.setName("MyJavaThread");
        t.setPriority(Thread.MAX_PRIORITY);

        t.start();
    }
}
