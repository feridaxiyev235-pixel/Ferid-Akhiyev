
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// BANK MANAGEMENT SYSTEM
public class Main {

    static Scanner sc = new Scanner(System.in);
    static Map<String, User> users = new LinkedHashMap<>();
    static Map<String, Account> accounts = new LinkedHashMap<>();
    static List<Transaction> transactions = new ArrayList<>();
    static List<Loan> loans = new ArrayList<>();

    static int accountCounter = 1001;
    static int transactionCounter = 1;
    static int loanCounter = 1;

    static final BigDecimal ZERO = BigDecimal.ZERO;

    enum Role {
        ADMIN, CUSTOMER
    }

    enum AccountType {
        CURRENT, SAVINGS
    }

    enum LoanStatus {
        PENDING, APPROVED, REJECTED, PAID
    }

    // ================= USER CLASS =================

    static class User {
        String username;
        String password;
        String fullName;
        Role role;

        User(String username, String password,
             String fullName, Role role) {
            this.username = username;
            this.password = password;
            this.fullName = fullName;
            this.role = role;
        }
    }

    // ================= ACCOUNT CLASS =================

    static class Account {
        String accountNumber;
        String owner;
        AccountType type;
        BigDecimal balance;
        boolean active;

        Account(String accountNumber, String owner,
                AccountType type, BigDecimal balance) {
            this.accountNumber = accountNumber;
            this.owner = owner;
            this.type = type;
            this.balance = balance;
            this.active = true;
        }
    }

    // ================= TRANSACTION CLASS =================

    static class Transaction {
        int id;
        String type;
        String from;
        String to;
        BigDecimal amount;
        LocalDateTime date;

        Transaction(int id, String type, String from,
                    String to, BigDecimal amount) {
            this.id = id;
            this.type = type;
            this.from = from;
            this.to = to;
            this.amount = amount;
            this.date = LocalDateTime.now();
        }

        void display() {
            System.out.println("--------------------------------");
            System.out.println("Transaction ID: " + id);
            System.out.println("Type: " + type);
            System.out.println("From: " + from);
            System.out.println("To: " + to);
            System.out.println("Amount: " + amount + " AZN");
            System.out.println("Date: " +
                    date.format(DateTimeFormatter.ofPattern(
                            "dd.MM.yyyy HH:mm:ss")));
        }
    }

    // ================= LOAN CLASS =================

    static class Loan {
        int id;
        String owner;
        String accountNumber;
        BigDecimal amount;
        BigDecimal remaining;
        LoanStatus status;

        Loan(int id, String owner, String accountNumber,
             BigDecimal amount) {
            this.id = id;
            this.owner = owner;
            this.accountNumber = accountNumber;
            this.amount = amount;
            this.remaining = amount;
            this.status = LoanStatus.PENDING;
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        users.put("admin",
                new User("admin", "admin123",
                        "Bank Administrator", Role.ADMIN));

        System.out.println("=================================");
        System.out.println("     BANK MANAGEMENT SYSTEM");
        System.out.println("=================================");

        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> login();
                case 2 -> register();
                case 3 -> {
                    System.out.println("Bank system closed!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ================= REGISTER =================

    static void register() {

        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Username: ");
        String username = sc.nextLine().trim();

        if (username.isEmpty() || users.containsKey(username)) {
            System.out.println("Username is invalid or already exists!");
            return;
        }

        System.out.print("Full name: ");
        String name = sc.nextLine().trim();

        System.out.print("Password: ");
        String password = sc.nextLine();

        if (name.isEmpty() || password.length() < 4) {
            System.out.println("Name or password is invalid!");
            return;
        }

        User user = new User(username, password,
                name, Role.CUSTOMER);

        users.put(username, user);

        createAccount(username, AccountType.CURRENT);

        System.out.println("Registration successful!");
        System.out.println("Your bank account has been created.");
    }

    // ================= LOGIN =================

    static void login() {

        System.out.println("\n--- LOGIN ---");

        System.out.print("Username: ");
        String username = sc.nextLine().trim();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = users.get(username);

        if (user == null || !user.password.equals(password)) {
            System.out.println("Incorrect username or password!");
            return;
        }

        System.out.println("\nWelcome, " + user.fullName);

        if (user.role == Role.ADMIN) {
            adminMenu();
        } else {
            customerMenu(user);
        }
    }

    // ================= ACCOUNT CREATION =================

    static void createAccount(String username, AccountType type) {

        String number = String.valueOf(accountCounter++);

        Account account = new Account(
                number, username, type, ZERO);

        accounts.put(number, account);

        System.out.println("Account number: " + number);
    }

    // ================= CUSTOMER MENU =================

    static void customerMenu(User user) {

        while (true) {

            System.out.println("\n========== CUSTOMER PANEL ==========");
            System.out.println("1. My accounts");
            System.out.println("2. Open savings account");
            System.out.println("3. Deposit money");
            System.out.println("4. Withdraw money");
            System.out.println("5. Transfer money");
            System.out.println("6. Transaction history");
            System.out.println("7. Apply for loan");
            System.out.println("8. My loans");
            System.out.println("9. Repay loan");
            System.out.println("0. Logout");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> showAccounts(user.username);

                case 2 -> {
                    createAccount(user.username, AccountType.SAVINGS);
                }

                case 3 -> deposit(user.username);

                case 4 -> withdraw(user.username);

                case 5 -> transfer(user.username);

                case 6 -> showHistory(user.username);

                case 7 -> applyLoan(user.username);

                case 8 -> showLoans(user.username);

                case 9 -> repayLoan(user.username);

                case 0 -> {
                    System.out.println("Logged out!");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ================= SHOW ACCOUNTS =================

    static void showAccounts(String username) {

        System.out.println("\n--- MY ACCOUNTS ---");

        for (Account a : accounts.values()) {

            if (a.owner.equals(username)) {

                System.out.println("Account: " + a.accountNumber);
                System.out.println("Type: " + a.type);
                System.out.println("Balance: " + a.balance + " AZN");
                System.out.println("Status: " +
                        (a.active ? "ACTIVE" : "BLOCKED"));
                System.out.println("-----------------------");
            }
        }
    }

    // ================= DEPOSIT =================

    static void deposit(String username) {

        Account account = getOwnAccount(username);

        if (account == null) return;

        BigDecimal amount = readMoney("Deposit amount: ");

        if (amount.compareTo(ZERO) <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (!account.active) {
            System.out.println("Account is blocked!");
            return;
        }

        account.balance = account.balance.add(amount);

        addTransaction("DEPOSIT", "-", account.accountNumber, amount);

        System.out.println("Deposit successful!");
        System.out.println("New balance: " + account.balance);
    }

    // ================= WITHDRAW =================

    static void withdraw(String username) {

        Account account = getOwnAccount(username);

        if (account == null) return;

        BigDecimal amount = readMoney("Withdraw amount: ");

        if (amount.compareTo(ZERO) <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (!account.active) {
            System.out.println("Account is blocked!");
            return;
        }

        if (account.balance.compareTo(amount) < 0) {
            System.out.println("Insufficient balance!");
            return;
        }

        account.balance = account.balance.subtract(amount);

        addTransaction("WITHDRAW",
                account.accountNumber, "-", amount);

        System.out.println("Withdrawal successful!");
        System.out.println("New balance: " + account.balance);
    }

    // ================= TRANSFER =================

    static void transfer(String username) {

        Account sender = getOwnAccount(username);

        if (sender == null) return;

        System.out.print("Receiver account number: ");
        String receiverNumber = sc.nextLine().trim();

        Account receiver = accounts.get(receiverNumber);

        if (receiver == null ||
                !receiver.active ||
                !sender.active ||
                receiver.owner.equals(username)) {
            System.out.println("Invalid receiver or account!");
            return;
        }

        BigDecimal amount = readMoney("Transfer amount: ");

        if (amount.compareTo(ZERO) <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (sender.balance.compareTo(amount) < 0) {
            System.out.println("Insufficient balance!");
            return;
        }

        sender.balance = sender.balance.subtract(amount);
        receiver.balance = receiver.balance.add(amount);

        addTransaction("TRANSFER",
                sender.accountNumber,
                receiver.accountNumber, amount);

        System.out.println("Transfer successful!");
    }

    // ================= TRANSACTION HISTORY =================

    static void showHistory(String username) {

        System.out.println("\n--- TRANSACTION HISTORY ---");

        boolean found = false;

        for (Transaction t : transactions) {

            Account from = accounts.get(t.from);
            Account to = accounts.get(t.to);

            boolean belongs =
                    (from != null && from.owner.equals(username)) ||
                            (to != null && to.owner.equals(username));

            if (belongs) {
                t.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found.");
        }
    }

    static void addTransaction(String type, String from,
                               String to, BigDecimal amount) {

        transactions.add(new Transaction(
                transactionCounter++, type, from, to, amount));
    }

    // ================= LOAN APPLICATION =================

    static void applyLoan(String username) {

        Account account = getOwnAccount(username);

        if (account == null) return;

        BigDecimal amount = readMoney("Loan amount: ");

        if (amount.compareTo(ZERO) <= 0 ||
                amount.compareTo(new BigDecimal("100000")) > 0) {
            System.out.println("Loan amount must be between 0 and 100000!");
            return;
        }

        Loan loan = new Loan(
                loanCounter++, username,
                account.accountNumber, amount);

        loans.add(loan);

        System.out.println("Loan application submitted!");
        System.out.println("Loan ID: " + loan.id);
        System.out.println("Status: PENDING");
    }

    // ================= SHOW LOANS =================

    static void showLoans(String username) {

        System.out.println("\n--- MY LOANS ---");

        boolean found = false;

        for (Loan loan : loans) {

            if (loan.owner.equals(username)) {

                System.out.println("Loan ID: " + loan.id);
                System.out.println("Amount: " + loan.amount);
                System.out.println("Remaining: " + loan.remaining);
                System.out.println("Status: " + loan.status);
                System.out.println("---------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No loans found.");
        }
    }

    // ================= REPAY LOAN =================

    static void repayLoan(String username) {

        int id = readInt("Enter loan ID: ");

        Loan selected = null;

        for (Loan loan : loans) {
            if (loan.id == id && loan.owner.equals(username)
                    && loan.status == LoanStatus.APPROVED) {
                selected = loan;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Approved loan not found!");
            return;
        }

        Account account = accounts.get(selected.accountNumber);

        if (account == null || !account.active) {
            System.out.println("Account is unavailable!");
            return;
        }

        BigDecimal amount = readMoney("Payment amount: ");

        if (amount.compareTo(ZERO) <= 0 ||
                amount.compareTo(selected.remaining) > 0) {
            System.out.println("Invalid payment amount!");
            return;
        }

        if (account.balance.compareTo(amount) < 0) {
            System.out.println("Insufficient balance!");
            return;
        }

        account.balance = account.balance.subtract(amount);
        selected.remaining = selected.remaining.subtract(amount);

        addTransaction("LOAN PAYMENT",
                account.accountNumber, "BANK", amount);

        if (selected.remaining.compareTo(ZERO) == 0) {
            selected.status = LoanStatus.PAID;
            System.out.println("Loan fully paid!");
        } else {
            System.out.println("Payment successful!");
            System.out.println("Remaining debt: " + selected.remaining);
        }
    }

    // ================= ADMIN MENU =================

    static void adminMenu() {

        while (true) {

            System.out.println("\n========== ADMIN PANEL ==========");
            System.out.println("1. All customers");
            System.out.println("2. All bank accounts");
            System.out.println("3. All transactions");
            System.out.println("4. View loan applications");
            System.out.println("5. Approve loan");
            System.out.println("6. Reject loan");
            System.out.println("7. Block / Unblock account");
            System.out.println("8. Apply savings interest");
            System.out.println("0. Logout");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1 -> showCustomers();

                case 2 -> showAllAccounts();

                case 3 -> showAllTransactions();

                case 4 -> showAllLoans();

                case 5 -> changeLoanStatus(LoanStatus.APPROVED);

                case 6 -> changeLoanStatus(LoanStatus.REJECTED);

                case 7 -> toggleAccountStatus();

                case 8 -> applyInterest();

                case 0 -> {
                    System.out.println("Admin logged out!");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADMIN FUNCTIONS =================

    static void showCustomers() {

        System.out.println("\n--- CUSTOMERS ---");

        for (User user : users.values()) {

            if (user.role == Role.CUSTOMER) {
                System.out.println("Name: " + user.fullName);
                System.out.println("Username: " + user.username);
                System.out.println("--------------------");
            }
        }
    }

    static void showAllAccounts() {

        System.out.println("\n--- ALL ACCOUNTS ---");

        for (Account a : accounts.values()) {

            System.out.println("Account: " + a.accountNumber);
            System.out.println("Owner: " + a.owner);
            System.out.println("Type: " + a.type);
            System.out.println("Balance: " + a.balance);
            System.out.println("Status: " +
                    (a.active ? "ACTIVE" : "BLOCKED"));
            System.out.println("--------------------");
        }
    }

    static void showAllTransactions() {

        System.out.println("\n--- ALL TRANSACTIONS ---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions!");
            return;
        }

        for (Transaction t : transactions) {
            t.display();
        }
    }

    static void showAllLoans() {

        System.out.println("\n--- LOAN APPLICATIONS ---");

        if (loans.isEmpty()) {
            System.out.println("No loan applications!");
            return;
        }

        for (Loan loan : loans) {

            System.out.println("Loan ID: " + loan.id);
            System.out.println("Customer: " + loan.owner);
            System.out.println("Amount: " + loan.amount);
            System.out.println("Remaining: " + loan.remaining);
            System.out.println("Status: " + loan.status);
            System.out.println("--------------------");
        }
    }

    static void changeLoanStatus(LoanStatus status) {

        int id = readInt("Enter loan ID: ");

        for (Loan loan : loans) {

            if (loan.id == id &&
                    loan.status == LoanStatus.PENDING) {

                loan.status = status;

                if (status == LoanStatus.APPROVED) {

                    Account account =
                            accounts.get(loan.accountNumber);

                    account.balance =
                            account.balance.add(loan.amount);

                    addTransaction("LOAN APPROVED",
                            "BANK", account.accountNumber,
                            loan.amount);

                    System.out.println("Loan approved and money transferred!");
                } else {
                    System.out.println("Loan rejected!");
                }

                return;
            }
        }

        System.out.println("Pending loan not found!");
    }

    static void toggleAccountStatus() {

        System.out.print("Enter account number: ");
        String number = sc.nextLine().trim();

        Account account = accounts.get(number);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        account.active = !account.active;

        System.out.println("New status: " +
                (account.active ? "ACTIVE" : "BLOCKED"));
    }

    // ================= SAVINGS INTEREST =================

    static void applyInterest() {

        BigDecimal rate = new BigDecimal("0.02");

        for (Account account : accounts.values()) {

            if (account.type == AccountType.SAVINGS
                    && account.active) {

                BigDecimal interest =
                        account.balance.multiply(rate);

                account.balance =
                        account.balance.add(interest);

                if (interest.compareTo(ZERO) > 0) {
                    addTransaction("INTEREST",
                            "BANK", account.accountNumber,
                            interest);
                }
            }
        }

        System.out.println("2% savings interest applied!");
    }

    // ================= HELPER METHODS =================

    static Account getOwnAccount(String username) {

        System.out.print("Enter account number: ");
        String number = sc.nextLine().trim();

        Account account = accounts.get(number);

        if (account == null || !account.owner.equals(username)) {
            System.out.println("Account not found!");
            return null;
        }

        if (!account.active) {
            System.out.println("Account is blocked!");
            return null;
        }

        return account;
    }

    static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static BigDecimal readMoney(String message) {

        while (true) {
            System.out.print(message);

            try {
                BigDecimal amount = new BigDecimal(
                        sc.nextLine().trim().replace(",", "."));

                return amount;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }
}
