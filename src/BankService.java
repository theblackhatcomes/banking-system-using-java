import java.util.ArrayList;
import java.util.List;

public class BankService {
    private List<Account> accounts;

    public BankService() {
        this.accounts = new ArrayList<>();
    }

    // Add new account to the bank
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Deposit money
    public void deposit(Account account, double amount) {
        if (amount > 0) {
            account.setBalance(account.getBalance() + amount);
            System.out.println("Deposited " + amount + " to account " + account.getAccountNumber());
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(Account account, double amount) {
        if (amount > 0 && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Withdrew " + amount + " from account " + account.getAccountNumber());
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    // Transfer money between accounts
    public void transfer(Account fromAccount, Account toAccount, double amount) {
        if (amount > 0 && fromAccount.getBalance() >= amount) {
            fromAccount.setBalance(fromAccount.getBalance() - amount);
            toAccount.setBalance(toAccount.getBalance() + amount);
            System.out.println("Transferred " + amount + " from account "
                    + fromAccount.getAccountNumber() + " to account " + toAccount.getAccountNumber());
        } else {
            System.out.println("Invalid transfer amount or insufficient balance.");
        }
    }

    // Get balance
    public double getBalance(Account account) {
        return account.getBalance();
    }

    // Show all accounts
    public void listAccounts() {
        for (Account acc : accounts) {
            System.out.println("Account " + acc.getAccountNumber() + " | Balance: " + acc.getBalance());
        }
    }
}
