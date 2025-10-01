package service;

import java.util.HashMap;
import java.util.Map;

public class UserAuth {
    private Map<String, String> users = new HashMap<>();
    private String currentUser;

    public UserAuth() {
        users.put("alice", "alicepass");
        users.put("bob", "bobpass");
    }

    public boolean login(String username, String password) {
        if (users.containsKey(username) && users.get(username).equals(password)) {
            currentUser = username;
            System.out.println("User " + username + " logged in successfully.");
            return true;
        }
        System.out.println("Invalid username or password.");
        return false;
    }

    public void logout() {
        System.out.println("User " + currentUser + " logged out.");
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public String getCurrentUser() {
        return currentUser;
    }
}
