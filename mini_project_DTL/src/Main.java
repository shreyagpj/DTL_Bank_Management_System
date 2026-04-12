import java.util.*;
import main_package.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        Bank bank = new Bank();
        User currentUser = null;

        while (true) {
            try {
                if (currentUser == null) {
                    // Login Menu
                    System.out.println("\n1. Signup\n2. Login\n3. Exit");
                    int ch = sc.nextInt();

                    if (ch == 1) {
                        System.out.print("Username: ");
                        String u = sc.next();
                        System.out.print("Password: ");
                        String p = sc.next();
                        System.out.print("Confirm: ");
                        String c = sc.next();

                        auth.signup(u, p, c);
                    } else if (ch == 2) {
                        System.out.print("Username: ");
                        String u = sc.next();
                        System.out.print("Password: ");
                        String p = sc.next();

                        currentUser = auth.login(u, p);
                        System.out.println("Login successful!");
                    } else break;
                } else {
                    // Banking Menu
                    System.out.println("\n1.Create Account\n2.Deposit\n3.Withdraw\n4.Display\n5.Logout");
                    int ch = sc.nextInt();

                    if (ch == 1) {
                        System.out.println("1.Savings 2.Current");
                        int type = sc.nextInt();
                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();

                        if (type == 1)
                            bank.createAccount(currentUser, new SavingsAccount(currentUser.getUsername(), bal, 0.05));
                        else
                            bank.createAccount(currentUser, new CurrentAccount(currentUser.getUsername(), bal, 1000));
                    }

                    else if (ch == 2) {
                        System.out.print("Acc No: ");
                        int acc = sc.nextInt();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();
                        bank.deposit(currentUser, acc, amt);
                    }

                    else if (ch == 3) {
                        System.out.print("Acc No: ");
                        int acc = sc.nextInt();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();
                        bank.withdraw(currentUser, acc, amt);
                    }

                    else if (ch == 4) {
                        bank.displayAccounts(currentUser);
                    }

                    else if (ch == 5) {
                        currentUser = null;
                    }
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}