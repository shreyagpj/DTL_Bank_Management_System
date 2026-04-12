package main_package;

import java.util.*;

// User class
public class User {
    private String username;
    private String password;
    private List<Account> accounts = new ArrayList<>();

    public User(String username, String password) throws Exception {
        this.username = username;
        setPassword(password);
    }

    public void setPassword(String password) throws Exception {
        if (!PasswordValidator.isValid(password))
            throw new Exception("Weak password!");

        this.password = password;
    }

    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    public void changePassword(String oldPass, String newPass) throws Exception {
        if (!checkPassword(oldPass))
            throw new Exception("Wrong old password!");

        setPassword(newPass);
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public String getUsername() {
        return username;
    }
}