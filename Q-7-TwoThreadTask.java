class NumberThread extends Thread {

    @Override
    public void run() {
        System.out.println("Number Thread Started");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println("Number Thread interrupted.");
            }
        }
    }
}

class AlphabetThread implements Runnable {

    @Override
    public void run() {
        System.out.println("Alphabet Thread Started");

        for (char ch = 'A'; ch <= 'J'; ch++) {
            System.out.println("Alphabet: " + ch);

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println("Alphabet Thread interrupted.");
            }
        }
    }
}

public class TwoThreadTask {
    public static void main(String[] args) {

        NumberThread numberThread = new NumberThread();

        Thread alphabetThread = new Thread(new AlphabetThread());

        numberThread.setName("NumberThread");
        alphabetThread.setName("AlphabetThread");

        numberThread.setPriority(Thread.MAX_PRIORITY);
        alphabetThread.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Number Thread Priority: "
                + numberThread.getPriority());

        System.out.println("Alphabet Thread Priority: "
                + alphabetThread.getPriority());

        numberThread.start();
        alphabetThread.start();
    }
}
