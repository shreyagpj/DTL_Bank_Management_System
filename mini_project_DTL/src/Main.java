import java.util.*;
import main_package.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();
        Bank bank = new Bank();

        User currentUser = null;

        while (true) {
            try {
                System.out.println("\n1. Signup");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Username: ");
                        String username = sc.nextLine();

                        System.out.print("Password: ");
                        String password = sc.nextLine();

                        System.out.print("Confirm Password: ");
                        String confirm = sc.nextLine();

                        authService.signup(username, password, confirm);
                        System.out.println("Signup successful!");
                        break;

                    case 2:
                        System.out.print("Username: ");
                        String u = sc.nextLine();

                        System.out.print("Password: ");
                        String p = sc.nextLine();

                        currentUser = authService.login(u, p);
                        System.out.println("Login successful!");
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        return;
                }

                // AFTER LOGIN
                while (currentUser != null) {
                    try {
                        System.out.println("\n1. Create Account");
                        System.out.println("2. Deposit");
                        System.out.println("3. Withdraw");
                        System.out.println("4. Display Accounts");
                        System.out.println("5. Transactions");
                        System.out.println("6. Change Password");
                        System.out.println("7. Logout");
                        System.out.print("Enter choice: ");

                        int ch = sc.nextInt();

                        switch (ch) {

                            case 1:
                                System.out.println("1. SAVINGS");
                                System.out.println("2. CURRENT");
                                int type = sc.nextInt();

                                System.out.print("Initial Balance: ");
                                double bal = sc.nextDouble();

                                Account acc;
                                if (type == 1) {
                                    acc = new SavingsAccount(currentUser.getUsername(), bal, 0.05);
                                } else {
                                    acc = new CurrentAccount(currentUser.getUsername(), bal, 1000);
                                }

                                bank.createAccount(currentUser, acc);
                                System.out.println("Account created!");
                                break;

                            case 2:
                                System.out.print("Account No: ");
                                int accNo = sc.nextInt();

                                System.out.print("Amount: ");
                                double amt = sc.nextDouble();

                                bank.deposit(currentUser, accNo, amt);
                                System.out.println("Deposit successful!");
                                break;

                            case 3:
                                System.out.print("Account No: ");
                                int accNoW = sc.nextInt();

                                System.out.print("Amount: ");
                                double amtW = sc.nextDouble();

                                bank.withdraw(currentUser, accNoW, amtW);
                                System.out.println("Withdrawal successful!");
                                break;

                            case 4:
                                bank.displayAccounts(currentUser);
                                break;

                            case 5:
                                System.out.print("Account No: ");
                                int accNoT = sc.nextInt();

                                bank.showTransactions(currentUser, accNoT);
                                break;

                            case 6:
                                sc.nextLine();
                                System.out.print("Old Password: ");
                                String oldPass = sc.nextLine();

                                System.out.print("New Password: ");
                                String newPass = sc.nextLine();

                                currentUser.changePassword(oldPass, newPass);
                                System.out.println("Password changed!");
                                break;

                            case 7:
                                currentUser = null;
                                System.out.println("Logged out!");
                                break;
                        }

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
