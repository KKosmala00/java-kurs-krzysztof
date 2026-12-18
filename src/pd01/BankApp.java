package pd01;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        String[] owners = {"Anna", "Bartek", "Celina"};
        double[] balances = {1000, 250, 0};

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
                case 1: printAccounts(owners, balances);
                    break;
                case 2: deposit(owners,balances,scanner);
                    break;
                case 3:
                    if (!withdraw(owners, balances, scanner)) {
                        System.out.println("Wypłata nie powiodła się.");
                    }
                    break;
                case 4: transfer(owners,balances,scanner);
                    break;
                case 0: System.out.println("Dziękujemy za korzystanie z naszej aplikacji!");
                    break;
                default:
                    System.out.println("\nNie ma takiej opcji w menu! Wybierz poprawną liczbę!");
            }
        } while (choice != 0);
        scanner.close();
    }
    public static void printAccounts(String[] owners, double[] balances) {
        System.out.println("============Lista dostępnych kont w banku============");

        for (int i = 0; i < owners.length; i++) {
            System.out.println("Numer konta: " + i +
                    " || Właściciel: " + owners[i] +
                    " || Saldo: " + balances[i] + " zł");
        }
    }
    public static void deposit(String[] owners, double[] balances, Scanner scanner) {
        printAccounts(owners,balances);
        System.out.println("\n=======================WPŁATA=======================");
        System.out.print("Podaj numer konta: ");
        int accountIndex = scanner.nextInt();

        if (accountIndex < 0 || accountIndex >= balances.length){
            System.out.println("\nNie znaleziono konta");
            return;
        }
        System.out.print("Podaj kwotę wpłaty: ");
        double amount = scanner.nextDouble();
        if (amount<=0){
            System.out.println("Kwota wpłaty musi być większa niż 0!");
            return;
        }
        balances[accountIndex] += amount;
        System.out.println("Wpłacono " + amount + " zł  || "  +
                " saldo po wpłacie: " + balances[accountIndex] + " zł");
    }
    public static boolean withdraw(String[] owners, double[] balances, Scanner scanner) {
        printAccounts(owners, balances);
        System.out.println("\n======================WYPŁATA======================");
        System.out.print("Podaj numer konta: ");
        int accountIndex = scanner.nextInt();

        if (accountIndex < 0 || accountIndex >= balances.length) {
            System.out.println("\nNie znaleziono konta");
            return false;
        }
        System.out.print("Podaj kwotę wypłaty: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Kwota wypłaty musi być większa niż 0!");
            return false;
        }
        if (amount > balances[accountIndex]) {
            System.out.println("\nBrak wystarczających środków! Dostępne saldo: " + balances[accountIndex] + " zł");
            return false;
        }
        balances[accountIndex] -= amount;
        System.out.println("Wypłacono " + amount + " zł  || " +
                " saldo po wypłacie: " + balances[accountIndex] + " zł");
        return true;
    }

    public static void transfer(String[] owners, double[] balances, Scanner scanner) {
        printAccounts(owners, balances);
        System.out.println("\n======================PRZELEW======================");

        System.out.print("Podaj numer konta nadawcy: ");
        int fromIndex = scanner.nextInt();
        if (fromIndex < 0 || fromIndex >= balances.length) {
            System.out.println("Nie znaleziono konta nadawcy.");
            return;
        }

        System.out.print("Podaj numer konta odbiorcy: ");
        int toIndex = scanner.nextInt();
        if (toIndex < 0 || toIndex >= balances.length) {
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

        if (amount > balances[fromIndex]) {
            System.out.println("Brak wystarczających środków na koncie " + owners[fromIndex] +
                    "! Dostępne saldo: " + balances[fromIndex] + " zł");
            return;
        }

        balances[fromIndex] -= amount;
        balances[toIndex] += amount;

        System.out.println("Przelano " + amount + " zł od " + owners[fromIndex] +
                " do " + owners[toIndex] + ".");
        System.out.println("Nowe saldo (" + owners[fromIndex] + "): " + balances[fromIndex] + " zł");
        System.out.println("Nowe saldo (" + owners[toIndex] + "): " + balances[toIndex] + " zł");
    }

}