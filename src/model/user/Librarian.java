package src.model.user;

public class Librarian extends User {
    private static final long serialVersionUID = 1L;
    
    private String employeeId;
    private String department;
    private double salary;
    
    public Librarian(String id, String name, String email, String phone, String address) {
        super(id, name, email, phone, address);
        this.department = "LIBRARY_SERVICES";
    }
    
    @Override
    public String getRole() {
        return "LIBRARIAN";
    }
    
    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    
    @Override
    public String toString() {
        return super.toString() + ", Librarian{" +
                "employeeId='" + employeeId + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
