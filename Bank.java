import java.util.HashMap;

public class Bank {

    private HashMap<Integer, BankAccount> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public void createAccount(int accNo, String name, double balance) {

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }

        BankAccount account = new BankAccount(accNo, name, balance);
        accounts.put(accNo, account);

        System.out.println("Account created successfully.");
    }

    public void deposit(int accNo, double amount) {

        BankAccount account = accounts.get(accNo);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.deposit(amount);
    }

    public void withdraw(int accNo, double amount) {

        BankAccount account = accounts.get(accNo);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.withdraw(amount);
    }

    public void viewAccount(int accNo) {

        BankAccount account = accounts.get(accNo);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.displayDetails();
    }
}