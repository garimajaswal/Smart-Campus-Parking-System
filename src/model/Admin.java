
package model;

public class Admin extends User {

    private String adminId;

    public Admin(int userId, String name, String email,
                 String passwordHash, String adminId) {

        super(userId, name, email, passwordHash);
        this.adminId = adminId;
    }

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public void displayAdmin() {
        displayUser();
        System.out.println("Admin ID: " + adminId);
    }
}
