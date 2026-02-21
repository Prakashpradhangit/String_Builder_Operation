import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class ConcurrentBank {

    private final Map<Integer, BankAccount> accounts = new ConcurrentHashMap<>();

    public void createAccount(int accountNumber, double initialBalance) {
        accounts.put(accountNumber, new BankAccount(accountNumber, initialBalance));
    }

    public boolean transfer(int fromAcc, int toAcc, double amount) {

        BankAccount from = accounts.get(fromAcc);
        BankAccount to = accounts.get(toAcc);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Account not found");
        }

        // Prevent deadlock using ordered locking
        BankAccount first = fromAcc < toAcc ? from : to;
        BankAccount second = fromAcc < toAcc ? to : from;

        first.getLock().lock();
        second.getLock().lock();

        try {

            if (from.getBalance() < amount) {
                return false;
            }

            from.withdraw(amount);
            to.deposit(amount);

            return true;

        } finally {
            second.getLock().unlock();
            first.getLock().unlock();
        }
    }

    public double getTotalBalance() {

        List<BankAccount> list = new ArrayList<>(accounts.values());

        // lock all accounts
        for (BankAccount acc : list) {
            acc.getLock().lock();
        }

        try {
            double total = 0;

            for (BankAccount acc : list) {
                total += acc.getBalance();
            }

            return total;

        } finally {

            for (BankAccount acc : list) {
                acc.getLock().unlock();
            }
        }
    }
}