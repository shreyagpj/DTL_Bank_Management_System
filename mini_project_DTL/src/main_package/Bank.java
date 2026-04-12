package main_package;

// Bank class
public class Bank {

    public void createAccount(User user, Account acc) {
        user.addAccount(acc);
    }

    public Account findAccount(User user, int accNo) throws AccountNotFoundException {
        for (Account acc : user.getAccounts()) {
            if (acc.getAccountNumber() == accNo)
                return acc;
        }
        throw new AccountNotFoundException("Account not found!");
    }

    public void deposit(User user, int accNo, double amount) throws Exception {
        Account acc = findAccount(user, accNo);
        acc.deposit(amount);
    }

    public void withdraw(User user, int accNo, double amount) throws Exception {
        Account acc = findAccount(user, accNo);
        acc.withdraw(amount);
    }

    public void displayAccounts(User user) {
        for (Account acc : user.getAccounts())
            acc.display();
    }
}