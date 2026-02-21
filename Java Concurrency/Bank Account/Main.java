public class Main {

    public static void main(String[] args) throws InterruptedException {

        ConcurrentBank bank = new ConcurrentBank();
        

        bank.createAccount(1, 1000);
        bank.createAccount(2, 1000);
        bank.createAccount(3, 1000);

        Thread t1 = new Thread(() -> {

            for (int i = 0; i < 100; i++) {
                bank.transfer(1, 2, 5);
            }

        });

        Thread t2 = new Thread(() -> {

            for (int i = 0; i < 100; i++) {
                bank.transfer(2, 1, 5);
            }

        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total balance: " + bank.getTotalBalance());
    }
}