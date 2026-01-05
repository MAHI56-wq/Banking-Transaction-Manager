import java.util.Scanner;

public class AccountManager extends Account {
    private Account[] accounts = new Account[10];
    private int accountCount = 3;

    public AccountManager() {
        // Constructor Overloading demonstration
        accounts[0] = new Account();
        accounts[1] = new Account(101, "Alice");
        accounts[2] = new Account(102, "Bob", 5000.0);
    }

    public void menu() {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Account Menu ---");
            System.out.println("1. Create New Account");
            System.out.println("2. Debit");
            System.out.println("3. Credit");
            System.out.println("4. Transfer");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    createNewAccount(input);
                    break;
                case 2:
                    debitAccount(input);
                    break;
                case 3:
                    creditAccount(input);
                    break;
                case 4:
                    transferBalance(input);
                    break;
                case 5:
                    showAllAccounts();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void createNewAccount(Scanner input) {
        if (accountCount >= accounts.length) {
            System.out.println("Cannot create more accounts.");
            return;
        }
        System.out.print("Enter ID: ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter Balance: ");
        double balance = input.nextDouble();

        accounts[accountCount++] = new Account(id, name, balance);
        System.out.println("New account created.");
    }

    private void debitAccount(Scanner input) {
        System.out.print("Enter Account ID: ");
        int id = input.nextInt();
        System.out.print("Enter amount to debit: ");
        double amt = input.nextDouble();

        Account acc = findAccountById(id);
        if (acc != null) {
            acc.debit(amt);
        } else {
            System.out.println("Account not found.");
        }
    }

    private void creditAccount(Scanner input) {
        System.out.print("Enter Account ID: ");
        int id = input.nextInt();
        System.out.print("Enter amount to credit: ");
        double amt = input.nextDouble();

        Account acc = findAccountById(id);
        if (acc != null) {
            acc.credit(amt);
        } else {
            System.out.println("Account not found.");
        }
    }

    private void transferBalance(Scanner input) {
        System.out.print("Enter Source Account ID: ");
        int srcId = input.nextInt();
        System.out.print("Enter Destination Account ID: ");
        int dstId = input.nextInt();
        System.out.print("Enter Amount to transfer: ");
        double amt = input.nextDouble();

        Account src = findAccountById(srcId);
        Account dst = findAccountById(dstId);

        if (src != null && dst != null) {
            src.transfer(dst, amt);
        } else {
            System.out.println("One or both accounts not found.");
        }
    }

    private void showAllAccounts() {
        for (int i = 0; i < accountCount; i++) {
            accounts[i].display();
        }
    }

    private Account findAccountById(int id) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getId() == id) {
                return accounts[i];
            }
        }
        return null;
    }
}
