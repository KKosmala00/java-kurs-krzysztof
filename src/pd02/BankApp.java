package pd02;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        BankAccount[] accounts = {
                new BankAccount("Anna", 1000),
                new BankAccount("Bartek", 250),
                new BankAccount("Celina", 0)
        };
        Scanner scanner = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n========================MENU========================");
            System.out.println("1. Lista kont");
            System.out.println("2. Wpłata");
            System.out.println("3. Wypłata");
            System.out.println("4. Przelew");
            System.out.println("0. Koniec");
            System.out.print("Wybierz opcję: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1: printAccounts(accounts);
                    break;
                case 2: deposit(accounts,scanner);
                    break;
                case 3:
                    if (!withdraw(accounts, scanner)) {
                        System.out.println("Wypłata nie powiodła się.");
                    }
                    break;
                case 4: transfer(accounts,scanner);
                    break;
                case 0: System.out.println("Dziękujemy za korzystanie z naszej aplikacji!");
                    break;
                default:
                    System.out.println("\nNie ma takiej opcji w menu! Wybierz poprawną liczbę!");
            }
        } while (choice != 0);
        scanner.close();
    }
    public static void printAccounts(BankAccount[] accounts) {
        System.out.println("============Lista dostępnych kont w banku============");

        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Numer konta: " + i +
                    " || Właściciel: " + accounts[i].getOwner() +
                    " || Saldo: " + accounts[i].getBalance() + " zł");
        }
    }
    public static void deposit(BankAccount[] accounts, Scanner scanner) {
        printAccounts(accounts);
        System.out.println("\n=======================WPŁATA=======================");
        System.out.print("Podaj numer konta: ");
        int accountIndex = scanner.nextInt();

        if (accountIndex < 0 || accountIndex >= accounts.length){
            System.out.println("\nNie znaleziono konta");
            return;
        }
        System.out.print("Podaj kwotę wpłaty: ");
        double amount = scanner.nextDouble();
        if (amount<=0){
            System.out.println("Kwota wpłaty musi być większa niż 0!");
            return;
        }
        accounts[accountIndex].deposit(amount);
        System.out.println("Wpłacono " + amount + " zł  || "  +
                " saldo po wpłacie: " + accounts[accountIndex].getBalance() + " zł");
    }
    public static boolean withdraw(BankAccount[] accounts, Scanner scanner) {
        printAccounts(accounts);
        System.out.println("\n======================WYPŁATA======================");
        System.out.print("Podaj numer konta: ");
        int accountIndex = scanner.nextInt();

        if (accountIndex < 0 || accountIndex >= accounts.length) {
            System.out.println("\nNie znaleziono konta");
            return false;
        }
        System.out.print("Podaj kwotę wypłaty: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Kwota wypłaty musi być większa niż 0!");
            return false;
        }
        if (amount > accounts[accountIndex].getBalance()) {
            System.out.println("\nBrak wystarczających środków! Dostępne saldo: " + accounts[accountIndex].getBalance() + " zł");
            return false;
        }

        System.out.println("Wypłacono " + amount + " zł  || " +
                " saldo po wypłacie: " + accounts[accountIndex].getBalance() + " zł");
        return true;

    }

    public static void transfer(BankAccount[] accounts, Scanner scanner) {
        printAccounts(accounts);
        System.out.println("\n======================PRZELEW======================");

        System.out.print("Podaj numer konta nadawcy: ");
        int fromIndex = scanner.nextInt();
        if (fromIndex < 0 || fromIndex >= accounts.length) {
            System.out.println("Nie znaleziono konta nadawcy.");
            return;
        }

        System.out.print("Podaj numer konta odbiorcy: ");
        int toIndex = scanner.nextInt();
        if (toIndex < 0 || toIndex >= accounts.length) {
            System.out.println("Nie znaleziono konta odbiorcy.");
            return;
        }

        if (fromIndex == toIndex) {
            System.out.println("Nie można zrobić przelewu na to samo konto.");
            return;
        }

        System.out.print("Podaj kwotę przelewu: ");
        double amount = scanner.nextDouble();
        if (amount <= 0) {
            System.out.println("Kwota przelewu musi być większa niż 0!");
            return;
        }

        BankAccount fromAccount = accounts[fromIndex];
        BankAccount toAccount = accounts[toIndex];

        if (!fromAccount.withdraw(amount)) {
            System.out.println("Brak wystarczających środków na koncie " + accounts[fromIndex] +
                    "! Dostępne saldo: " + accounts[fromIndex] + " zł");
            return;
        }

        toAccount.deposit(amount);

        System.out.println("Przelano " + amount + " zł od " + accounts[fromIndex] +
                " do " + accounts[toIndex] + ".");
        System.out.println("Nowe saldo (" + accounts[fromIndex] + "): " + accounts[fromIndex] + " zł");
        System.out.println("Nowe saldo (" + accounts[toIndex] + "): " + accounts[toIndex] + " zł");
    }

}