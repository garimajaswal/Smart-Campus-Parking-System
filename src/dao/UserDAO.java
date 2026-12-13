
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.User;
import model.Student;
import model.Admin;

public class UserDAO {

    private Connection connection;

    public UserDAO(Connection connection) {
        this.connection = connection;
    }

    // Add a new user
    public boolean addUser(User user, String role) {

        String query = "INSERT INTO users (name, email, password_hash, role) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPasswordHash());
            ps.setString(4, role);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding user: " + e.getMessage());
            return false;
        }
    }

    // Find user using email
    public User findUserByEmail(String email) {

        String query = "SELECT * FROM users WHERE email = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("user_id");
                String name = rs.getString("name");
                String userEmail = rs.getString("email");
                String password = rs.getString("password_hash");
                String role = rs.getString("role");

                if (role.equalsIgnoreCase("STUDENT")) {
                    return new Student(id, name, userEmail, password, "ST" + id);
                }

                if (role.equalsIgnoreCase("ADMIN")) {
                    return new Admin(id, name, userEmail, password, "AD" + id);
                }

                return new User(id, name, userEmail, password);
            }

        } catch (SQLException e) {
            System.out.println("Error finding user: " + e.getMessage());
        }

        return null;
    }
}
