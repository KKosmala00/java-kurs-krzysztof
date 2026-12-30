package pd03;

public class BankAccount {
    private final String owner;
    private double balance;
    private int operationCount;
    private int ID;

    private static int accounstCount = 1000;


    public BankAccount(String owner, double balance, int operationCount) {
        accounstCount++;
        this.ID = accounstCount;
        this.owner = owner;
        this.balance = balance;
        this.operationCount = operationCount;
    }

    public BankAccount(String owner){
        this(owner,0,0);
    }

    public static int getAccounstCount() {
        return accounstCount - 1000;
    }
    public int getID() {
        return ID;
    }
    public int getOperationCount() {
        return operationCount;
    }
    public String getOwner() {
        return owner;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount <= 0 ) {
            System.out.println("Kwota wpłaty musi być większa niż 0!");
            return;
        }
        balance += amount;
        operationCount++;
    }
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Kwota wypłaty musi być większa niż 0!");
            return false;
        }else if (amount > 2000) {
            System.out.println("Maksymalna kwota wypłaty wynosi 2000 zł!");
            return false;
        }else if (amount > balance) {
            System.out.println("Nie masz wystarczających środków na koncie");
            return false;
        }
        balance -= amount;
        operationCount++;
        return true;
    }
}