
import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName,
                       double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Pul yatirma
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Pul ugurla yatirildi!");
        } else {
            System.out.println("Mebleg duzgun deyil!");
        }
    }

    // Pul cixarma
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Mebleg duzgun deyil!");
        } else if (amount > balance) {
            System.out.println("Balansda kifayet qeder pul yoxdur!");
        } else {
            balance -= amount;
            System.out.println("Pul ugurla cixarildi!");
        }
    }

    // Balansi goster
    public void showBalance() {
        System.out.println("Cari balans: " + balance + " AZN");
    }

    // Hesab melumatlari
    public void showAccountInfo() {
        System.out.println("\n--- Hesab melumatlari ---");
        System.out.println("Hesab nomresi: " + accountNumber);
        System.out.println("Sahib: " + ownerName);
        System.out.println("Balans: " + balance + " AZN");
    }

    // Pul kocurme
    public void transfer(BankAccount receiver, double amount) {
        if (receiver == null) {
            System.out.println("Hesab tapilmadi!");
        } else if (amount <= 0) {
            System.out.println("Mebleg duzgun deyil!");
        } else if (amount > balance) {
            System.out.println("Kifayet qeder balans yoxdur!");
        } else {
            balance -= amount;
            receiver.balance += amount;
            System.out.println("Pul ugurla kocuruldu!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BankAccount account1 = new BankAccount(
                "1001", "Ali", 1000
        );

        BankAccount account2 = new BankAccount(
                "1002", "Veli", 500
        );

        int choice;

        do {
            System.out.println("\n============================");
            System.out.println("     BANK MANAGEMENT SYSTEM");
            System.out.println("============================");
            System.out.println("1. Hesab melumatlari");
            System.out.println("2. Pul yatirma");
            System.out.println("3. Pul cixarma");
            System.out.println("4. Balansi yoxlama");
            System.out.println("5. Pul kocurme");
            System.out.println("6. Cixis");
            System.out.print("Seciminizi daxil edin: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    account1.showAccountInfo();
                    break;

                case 2:
                    System.out.print("Yatirilacaq mebleg: ");
                    double deposit = input.nextDouble();
                    account1.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Cixarilacaq mebleg: ");
                    double withdraw = input.nextDouble();
                    account1.withdraw(withdraw);
                    break;

                case 4:
                    account1.showBalance();
                    break;

                case 5:
                    System.out.print("Kocurulecek mebleg: ");
                    double amount = input.nextDouble();

                    System.out.println("1. Ali hesabina");
                    System.out.println("2. Veli hesabina");
                    System.out.print("Hesab secin: ");

                    int receiverChoice = input.nextInt();

                    if (receiverChoice == 1) {
                        account2.transfer(account1, amount);
                    } else if (receiverChoice == 2) {
                        account1.transfer(account2, amount);
                    } else {
                        System.out.println("Yanlis hesab secildi!");
                    }
                    break;

                case 6:
                    System.out.println("Bank sisteminden cixis edildi.");
                    break;

                default:
                    System.out.println("Yanlis secim! Yeniden cehd edin.");
            }

        } while (choice != 6);

        input.close();
    }
}
