package pd02;

public class BankAccount {
    private final String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Kwota wpłaty musi być większa niż 0!");
            return;
        }
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Kwota wpłaty musi być większa niż 0!");
            return false;
        }
        if (amount > balance) {
            System.out.println("Nie masz wystarczających środków na koncie");
            return false;
        }
        balance -= amount;
        return true;
    }
}