package main_package;

// Current Account
public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String name, double bal, double limit) {
        super(name, bal);
        this.overdraftLimit = limit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
        } else {
            throw new InsufficientFundsException("Overdraft limit exceeded!");
        }
    }
}