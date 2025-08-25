import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankService bankService = new BankService();

        // Create a user
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        User user = new User(username, password);

        // Create accounts
        System.out.print("How many accounts do you want to create? ");
        int numAccounts = scanner.nextInt();

        Account[] accounts = new Account[numAccounts];
        for (int i = 0; i < numAccounts; i++) {
            System.out.print("Enter account number for account " + (i + 1) + ": ");
            int accNum = scanner.nextInt();
            System.out.print("Enter initial balance: ");
            double balance = scanner.nextDouble();
            accounts[i] = new Account(accNum, balance);
            bankService.addAccount(accounts[i]);
        }

        // Operation loop
        boolean running = true;
        while (running) {
            System.out.println("\nChoose an operation:");
            System.out.println("1: Deposit  2: Withdraw  3: Transfer  4: Show Balances  5: Exit");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter account number: ");
                    int accNum = scanner.nextInt();
                    System.out.print("Enter amount to deposit: ");
                    double amount = scanner.nextDouble();
                    Account acc = findAccount(accounts, accNum);
                    if (acc != null) bankService.deposit(acc, amount);
                    else System.out.println("Account not found!");
                }
                case 2 -> {
                    System.out.print("Enter account number: ");
                    int accNum = scanner.nextInt();
                    System.out.print("Enter amount to withdraw: ");
                    double amount = scanner.nextDouble();
                    Account acc = findAccount(accounts, accNum);
                    if (acc != null) bankService.withdraw(acc, amount);
                    else System.out.println("Account not found!");
                }
                case 3 -> {
                    System.out.print("Enter source account number: ");
                    int fromAccNum = scanner.nextInt();
                    System.out.print("Enter destination account number: ");
                    int toAccNum = scanner.nextInt();
                    System.out.print("Enter amount to transfer: ");
                    double amount = scanner.nextDouble();
                    Account fromAcc = findAccount(accounts, fromAccNum);
                    Account toAcc = findAccount(accounts, toAccNum);
                    if (fromAcc != null && toAcc != null) bankService.transfer(fromAcc, toAcc, amount);
                    else System.out.println("One or both accounts not found!");
                }
                case 4 -> bankService.listAccounts();
                case 5 -> running = false;
                default -> System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }

    // Helper method to find an account by number
    private static Account findAccount(Account[] accounts, int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) return acc;
        }
        return null;
    }
}
