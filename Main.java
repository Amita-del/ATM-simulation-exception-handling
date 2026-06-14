import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM(500.00); // Initialize ATM with $500
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to the Java Dev Bank ATM ===");

        while (true) {
            System.out.printf("\nCurrent Balance: $%.2f%n", atm.getBalance());
            System.out.println("1. Deposit\n2. Withdraw\n3. Exit");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine().trim();

            if (choice.equals("3")) {
                System.out.println("Thank you for choosing us. Goodbye!");
                break;
            }

            try {
                if (choice.equals("1")) {
                    System.out.print("Enter deposit amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    atm.deposit(amount);
                    
                } else if (choice.equals("2")) {
                    System.out.print("Enter withdrawal amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    atm.withdraw(amount);
                    
                } else {
                    System.out.println("❌ Invalid option. Please select 1, 2, or 3.");
                }
                
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Input Error: Please enter a valid numerical amount.");
                
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Logic Error: " + e.getMessage());
                
            } catch (InsufficientFundsException e) {
                System.out.println("❌ " + e.getMessage());
                System.out.printf("   You are short by exactly: $%.2f%n", e.getShortfall());
            }
        }
        
        scanner.close();
    }
}