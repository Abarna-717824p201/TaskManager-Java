

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {
    private static int counter = 1;
    private int projectId;
    private String projectName;
    private String description;
    private Date deadline;
    private List<User> teamMembers;
    private List<Task> tasks;
    private String status;

    public Project(String projectName, String description, Date deadline) {
        this.projectId = counter++;
        this.projectName = projectName;
        this.description = description;
        this.deadline = deadline;
        this.teamMembers = new ArrayList<>();
        this.tasks = new ArrayList<>();
        this.status = "PLANNING";
    }

    // Getters and Setters
    public int getProjectId() { return projectId; }
    public String getProjectName() { return projectName; }
    public String getDescription() { return description; }
    public Date getDeadline() { return deadline; }
    public List<User> getTeamMembers() { return teamMembers; }
    public List<Task> getTasks() { return tasks; }
    public String getStatus() { return status; }

    public void setProjectName(String projectName) { this.projectName = projectName; }
    public void setDescription(String description) { this.description = description; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public void setStatus(String status) { this.status = status; }

    public void addTeamMember(User user) {
        teamMembers.add(user);
        System.out.println("Added " + user.getName() + " to project " + projectName);
    }

    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Added task '" + task.getTitle() + "' to project " + projectName);
    }

    public void displayProjectDetails() {
        System.out.println("Project ID: " + projectId + ", Name: " + projectName + 
                          ", Status: " + status + ", Deadline: " + deadline);
        System.out.println("Team Members: " + teamMembers.size());
        System.out.println("Tasks: " + tasks.size());
    }

    public void listAllTasks() {
        System.out.println("Tasks for project '" + projectName + "':");
        for (Task task : tasks) {
            task.displayTask();
        }
    }

    public int getCompletedTasksCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.getStatus().equals("DONE")) {
                count++;
            }
        }
        return count;
    }
}