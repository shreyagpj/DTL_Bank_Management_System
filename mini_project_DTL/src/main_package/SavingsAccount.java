package main_package;

// Savings Account
public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String name, double bal, double rate) {
        super(name, bal);
        this.interestRate = rate;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance >= amount) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
        } else {
            throw new InsufficientFundsException("Not enough balance!");
        }
    }

    // Apply interest
    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        history.add("Interest added: " + interest);
    }
}