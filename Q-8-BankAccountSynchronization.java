class BankAccount {
    private int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    synchronized void deposit(int amount) {
        System.out.println(
                Thread.currentThread().getName()
                        + " is depositing ₹" + amount
        );

        balance += amount;

        System.out.println(
                "Balance after deposit: ₹" + balance
        );
    }

    synchronized void withdraw(int amount) {
        System.out.println(
                Thread.currentThread().getName()
                        + " is withdrawing ₹" + amount
        );

        if (balance >= amount) {
            balance -= amount;

            System.out.println(
                    "Balance after withdrawal: ₹" + balance
            );
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    synchronized int getBalance() {
        return balance;
    }
}

class DepositThread extends Thread {
    private BankAccount account;

    DepositThread(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.deposit(5000);
    }
}

class WithdrawThread extends Thread {
    private BankAccount account;

    WithdrawThread(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.withdraw(3000);
    }
}

public class BankAccountSynchronization {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(10000);

        DepositThread depositThread = new DepositThread(account);
        WithdrawThread withdrawThread = new WithdrawThread(account);

        depositThread.setName("Deposit Thread");
        withdrawThread.setName("Withdraw Thread");

        depositThread.start();
        withdrawThread.start();

        try {
            depositThread.join();
            withdrawThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\n----- Final Account Balance -----");
        System.out.println("Final Balance: ₹" + account.getBalance());
    }
}
