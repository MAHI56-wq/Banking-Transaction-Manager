public class Account {
    private int id;
    private String name;
    private double balance;

    public Account() {
        this.id = 0;
        this.name = "Unknown";
        this.balance = 0.0;
    }

    public Account(int id, String name) {
        this.id = id;
        this.name = name;
        this.balance = 0.0;
    }

    public Account(int id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void credit(double amount) {
        balance += amount;
        System.out.println("Credited " + amount + ". New Balance: " + balance);
    }

    public void debit(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Debited " + amount + ". New Balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void transfer(Account destination, double amount) {
        if (balance >= amount) {
            balance -= amount;
            destination.balance += amount;
            System.out.println("Transferred " + amount + " to Account ID: " + destination.id);
        } else {
            System.out.println("Insufficient balance to transfer!");
        }
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Balance: " + balance);
    }
}
