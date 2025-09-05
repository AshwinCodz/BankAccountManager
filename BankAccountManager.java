import java.io.*;
import java.util.*;

class BankAccount implements Serializable {
    private int accNo;
    private String name;
    private double balance;

    public BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public int getAccNo() { return accNo; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    @Override
    public String toString() {
        return "AccNo: " + accNo + ", Name: " + name + ", Balance: " + balance;
    }
}

public class BankAccountManager {
    private static final String FILE_NAME = "accounts.dat";
    private static List<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        loadData();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bank Account Management ---");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Search Account");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount(sc);
                case 2 -> viewAccounts();
                case 3 -> deposit(sc);
                case 4 -> withdraw(sc);
                case 5 -> searchAccount(sc);
                case 6 -> saveData();
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    private static void createAccount(Scanner sc) {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        accounts.add(new BankAccount(accNo, name, balance));
        System.out.println("Account created successfully!");
    }

    private static void viewAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            accounts.forEach(System.out::println);
        }
    }

    private static void deposit(Scanner sc) {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        System.out.print("Enter Amount: ");
        double amt = sc.nextDouble();
        for (BankAccount acc : accounts) {
            if (acc.getAccNo() == accNo) {
                acc.deposit(amt);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    private static void withdraw(Scanner sc) {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        System.out.print("Enter Amount: ");
        double amt = sc.nextDouble();
        for (BankAccount acc : accounts) {
            if (acc.getAccNo() == accNo) {
                acc.withdraw(amt);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    private static void searchAccount(Scanner sc) {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        for (BankAccount acc : accounts) {
            if (acc.getAccNo() == accNo) {
                System.out.println(acc);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    // --- File Handling ---
    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
            System.out.println("Data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void loadData() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                accounts = (List<BankAccount>) ois.readObject();
                System.out.println("Data loaded successfully!");
            } catch (Exception e) {
                System.out.println("Error loading data: " + e.getMessage());
            }
        }
    }
}
