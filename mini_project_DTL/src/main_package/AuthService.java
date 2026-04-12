package main_package;

import java.util.*;

// Authentication Service
public class AuthService {
    private List<User> users = new ArrayList<>();

    public void signup(String username, String password, String confirm) throws Exception {
        for (User u : users) {
            if (u.getUsername().equals(username))
                throw new UserAlreadyExistsException("User already exists!");
        }

        if (!password.equals(confirm))
            throw new Exception("Passwords do not match!");

        users.add(new User(username, password));
    }

    public User login(String username, String password) throws Exception {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                if (u.checkPassword(password))
                    return u;
                else
                    throw new InvalidLoginException("Wrong password!");
            }
        }
        throw new InvalidLoginException("User not found!");
    }
}