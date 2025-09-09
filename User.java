

public class User {
    private static int counter = 1;
    private int userId;
    private String name;
    private String role;
    private String email;
    private String department;

    public User(String name, String role, String email, String department) {
        this.userId = counter++;
        this.name = name;
        this.role = role;
        this.email = email;
        this.department = department;
    }

    // Getters and Setters
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    
    public void setName(String name) { this.name = name; }
    public void setRole(String role) { this.role = role; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartment(String department) { this.department = department; }

    public void displayDetails() {
        System.out.println("User ID: " + userId + ", Name: " + name + 
                          ", Role: " + role + ", Email: " + email + 
                          ", Department: " + department);
    }

    public void workOnTask(Task task) {
        System.out.println(name + " is working on task: " + task.getTitle());
    }
}