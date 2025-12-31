package src.model.user;

public class Admin extends User {
    private static final long serialVersionUID = 1L;
    
    private String adminLevel;
    private String permissions;
    
    public Admin(String id, String name, String email, String phone, String address) {
        super(id, name, email, phone, address);
        this.adminLevel = "SUPER_ADMIN";
    }
    
    @Override
    public String getRole() {
        return "ADMIN";
    }
    
    // Getters and Setters
    public String getAdminLevel() { return adminLevel; }
    public void setAdminLevel(String adminLevel) { this.adminLevel = adminLevel; }
    
    public String getPermissions() { return permissions; }
    public void setPermissions(String permissions) { this.permissions = permissions; }
    
    @Override
    public String toString() {
        return super.toString() + ", Admin{" +
                "adminLevel='" + adminLevel + '\'' +
                ", permissions='" + permissions + '\'' +
                '}';
    }
}
