import java.util.Scanner;

public class SmartATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. VARIABLES & DATA TYPES (Initial Account State)
        final int CORRECT_PIN = 4321;
        double balance = 10000.00;
        final double MIN_BALANCE = 500.00;
        final double MAX_WITHDRAW_LIMIT = 25000.00;

        // Session Analytics Variables
        double totalDeposited = 0.0;
        double totalWithdrawn = 0.0;
        int transactionCount = 0;
        boolean isAuthenticated = false;

        System.out.println("==========================================");
        System.out.println("   WELCOME TO SMART-BANK ATM SIMULATOR    ");
        System.out.println("==========================================");

        // 2. FOR LOOP + IF-ELSE: Security Authentication (Max 3 Attempts)
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("\nEnter your 4-digit PIN (Attempt " + attempt + "/3): ");
            int enteredPin = sc.nextInt();

            if (enteredPin == CORRECT_PIN) {
                System.out.println("Authentication Successful! Welcome back.");
                isAuthenticated = true;
                break;
            } else {
                int remaining = 3 - attempt;
                if (remaining > 0) {
                    System.out.println("Incorrect PIN! Attempts remaining: " + remaining);
                }
            }
        }

        // Check if account got locked
        if (!isAuthenticated) {
            System.out.println("\n[SECURITY ALERT] 3 failed attempts. Your card is temporarily blocked.");
            sc.close();
            return; // Program yahin khatam
        }

        // 3. DO-WHILE LOOP + SWITCH: Main Banking Menu
        int choice;
        do {
            System.out.println("\n---------------- MAIN MENU ----------------");
            System.out.println("1. Check Account Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Session Mini-Statement (Analytics)");
            System.out.println("5. Exit");
            System.out.print("Select an option (1-5): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // Relational Operator Check for Low Balance Warning
                    System.out.printf("\nCurrent Available Balance: Rs. %.2f\n", balance);
                    if (balance < 1000.00) {
                        System.out.println("[Warning] Your balance is below Rs. 1000.");
                    }
                    break;

                case 2:
                    // WHILE LOOP: Input Validation for Deposit
                    double depositAmount;
                    while (true) {
                        System.out.print("\nEnter amount to deposit: Rs. ");
                        depositAmount = sc.nextDouble();
                        if (depositAmount <= 0) {
                            System.out.println("Invalid amount! Please enter an amount greater than 0.");
                        } else {
                            break;
                        }
                    }

                    // Arithmetic Operators to update state
                    balance += depositAmount;
                    totalDeposited += depositAmount;
                    transactionCount++;
                    System.out.printf("Rs. %.2f deposited successfully!\n", depositAmount);
                    System.out.printf("Updated Balance: Rs. %.2f\n", balance);
                    break;

                case 3:
                    // WHILE LOOP: Input Validation for Withdrawal
                    double withdrawAmount;
                    while (true) {
                        System.out.print("\nEnter amount to withdraw: Rs. ");
                        withdrawAmount = sc.nextDouble();
                        if (withdrawAmount <= 0) {
                            System.out.println("Invalid amount! Please enter an amount greater than 0.");
                        } else {
                            break;
                        }
                    }

                    // Logical & Relational Operators for Banking Rules
                    if (withdrawAmount > MAX_WITHDRAW_LIMIT) {
                        System.out.println("Transaction Failed! Exceeds single withdrawal limit of Rs. " + MAX_WITHDRAW_LIMIT);
                    } else if ((balance - withdrawAmount) < MIN_BALANCE) {
                        System.out.printf("Transaction Failed! Minimum balance of Rs. %.2f must be maintained.\n", MIN_BALANCE);
                        System.out.printf("Maximum you can withdraw right now: Rs. %.2f\n", (balance - MIN_BALANCE));
                    } else {
                        balance -= withdrawAmount;
                        totalWithdrawn += withdrawAmount;
                        transactionCount++;
                        System.out.printf("Please collect your cash: Rs. %.2f\n", withdrawAmount);
                        System.out.printf("Remaining Balance: Rs. %.2f\n", balance);
                    }
                    break;

                case 4:
                    // Session Analytics Summary
                    double netFlow = totalDeposited - totalWithdrawn;
                    System.out.println("\n========= SESSION MINI-STATEMENT =========");
                    System.out.println("Total Successful Transactions : " + transactionCount);
                    System.out.printf("Total Amount Deposited      : +Rs. %.2f\n", totalDeposited);
                    System.out.printf("Total Amount Withdrawn      : -Rs. %.2f\n", totalWithdrawn);
                    System.out.printf("Net Session Cash Flow       : Rs. %.2f\n", netFlow);
                    System.out.printf("Closing Balance             : Rs. %.2f\n", balance);
                    System.out.println("==========================================");
                    break;

                case 5:
                    System.out.println("\nThank you for banking with Smart-Bank ATM. Have a great day!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please select a valid option between 1 and 5.");
            }

        } while (choice != 5);

        sc.close();
    }
}
