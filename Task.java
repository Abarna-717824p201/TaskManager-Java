

import java.util.Date;

public class Task {
    private static int counter = 1;
    private int taskId;
    private String title;
    private String description;
    private String status;
    private User assignedUser;
    private Date deadline;
    private int priority;
    private Project project;

    public Task(String title, String description, Project project) {
        this.taskId = counter++;
        this.title = title;
        this.description = description;
        this.status = "TODO";
        this.project = project;
        this.priority = 1; // Default priority
    }

    // Getters and Setters
    public int getTaskId() { return taskId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public User getAssignedUser() { return assignedUser; }
    public Date getDeadline() { return deadline; }
    public int getPriority() { return priority; }
    public Project getProject() { return project; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(String status) { this.status = status; }
    public void setAssignedUser(User assignedUser) { this.assignedUser = assignedUser; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public void setPriority(int priority) { this.priority = priority; }
    public void setProject(Project project) { this.project = project; }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Task '" + title + "' status updated to: " + newStatus);
    }

    public void displayTask() {
        System.out.println("Task ID: " + taskId + ", Title: " + title + 
                          ", Status: " + status + ", Priority: " + priority);
        if (assignedUser != null) {
            System.out.println("  Assigned to: " + assignedUser.getName());
        }
        if (deadline != null) {
            System.out.println("  Deadline: " + deadline);
        }
    }

    public boolean isOverdue() {
        if (deadline == null) return false;
        return new Date().after(deadline) && !status.equals("DONE");
    }
}