
package service;

import dao.UserDAO;
import model.User;

public class AuthService {

    private UserDAO userDAO;

    public AuthService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    // Login using email and password
    public User login(String email, String password) {

        if (email == null || email.trim().isEmpty() ||
            password == null || password.isEmpty()) {

            System.out.println("Email and password cannot be empty.");
            return null;
        }

        email = email.trim();

        User user = userDAO.findUserByEmail(email);

        if (user == null) {
            System.out.println("User not found!");
            return null;
        }

        if (user.getPasswordHash().equals(password)) {
            System.out.println("Login successful!");
            return user;
        }

        System.out.println("Incorrect password!");
        return null;
    }

    // Register a new user
    public boolean register(User user, String role) {

        if (user == null || role == null ||
            user.getName() == null ||
            user.getEmail() == null ||
            user.getPasswordHash() == null) {

            System.out.println("Invalid user details.");
            return false;
        }

        if (user.getName().trim().isEmpty() ||
            user.getEmail().trim().isEmpty() ||
            user.getPasswordHash().isEmpty()) {

            System.out.println("All fields are required.");
            return false;
        }

        role = role.trim().toUpperCase();

        if (!role.equals("STUDENT") && !role.equals("ADMIN")) {
            System.out.println("Invalid user role!");
            return false;
        }

        user.setEmail(user.getEmail().trim());

        if (userDAO.findUserByEmail(user.getEmail()) != null) {
            System.out.println("Email already registered!");
            return false;
        }

        boolean result = userDAO.addUser(user, role);

        if (result) {
            System.out.println("Registration successful!");
            return true;
        }

        System.out.println("Registration failed!");
        return false;
    }
}
