
class FirstThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("First Thread: " + i);
        }
    }
}

class SecondThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Second Thread: " + i);
        }
    }
}

public class Question43 {
    public static void main(String[] args) {

        FirstThread t1 = new FirstThread();
        SecondThread t2 = new SecondThread();

        t1.start();

        try {
            t1.join();
        }
        catch (InterruptedException e) {
            System.out.println("First thread interrupted.");
            Thread.currentThread().interrupt();
            return;
        }

        t2.start();

        try {
            t2.join();
        }
        catch (InterruptedException e) {
            System.out.println("Second thread interrupted.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Both threads completed.");
    }
}
