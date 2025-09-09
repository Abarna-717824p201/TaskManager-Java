

public class Manager extends User {
    private int teamSize;
    private String[] projectsManaged;

    public Manager(String name, String email, String department, int teamSize, String[] projectsManaged) {
        super(name, "Manager", email, department);
        this.teamSize = teamSize;
        this.projectsManaged = projectsManaged;
    }

    public int getTeamSize() { return teamSize; }
    public String[] getProjectsManaged() { return projectsManaged; }

    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }
    public void setProjectsManaged(String[] projectsManaged) { this.projectsManaged = projectsManaged; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Team Size: " + teamSize + ", Projects Managed: " + 
                          String.join(", ", projectsManaged));
    }

    public void assignTask(Task task, User user) {
        System.out.println("Manager " + getName() + " is assigning task '" + 
                          task.getTitle() + "' to " + user.getName());
        task.setAssignedUser(user);
    }
}