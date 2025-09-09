

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TaskManager {
    private List<User> users;
    private List<Project> projects;
    private List<Task> tasks;

    public TaskManager() {
        this.users = new ArrayList<>();
        this.projects = new ArrayList<>();
        this.tasks = new ArrayList<>();
    }

    // User management
    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public User getUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    public List<User> getAllUsers() {
        return users;
    }

    // Project management
    public void addProject(Project project) {
        projects.add(project);
        System.out.println("Project added: " + project.getProjectName());
    }

    public Project getProjectById(int projectId) {
        for (Project project : projects) {
            if (project.getProjectId() == projectId) {
                return project;
            }
        }
        return null;
    }

    // Task management
    public void createTask(String title, String description, Project project) {
        Task task = new Task(title, description, project);
        tasks.add(task);
        project.addTask(task);
        System.out.println("Task created: " + title);
    }

    // Method overloading: assign task without deadline
    public void assignTask(Task task, User user) {
        task.setAssignedUser(user);
        System.out.println("Task '" + task.getTitle() + "' assigned to " + user.getName());
    }

    // Method overloading: assign task with deadline
    public void assignTask(Task task, User user, Date deadline) {
        task.setAssignedUser(user);
        task.setDeadline(deadline);
        System.out.println("Task '" + task.getTitle() + "' assigned to " + 
                          user.getName() + " with deadline: " + deadline);
    }

    public void updateTaskStatus(Task task, String status) {
        task.updateStatus(status);
    }

    public List<Task> getTasksByUser(User user) {
        List<Task> userTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getAssignedUser() != null && 
                task.getAssignedUser().getUserId() == user.getUserId()) {
                userTasks.add(task);
            }
        }
        return userTasks;
    }

    public List<Task> getTasksByStatus(String status) {
        List<Task> filteredTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getStatus().equals(status)) {
                filteredTasks.add(task);
            }
        }
        return filteredTasks;
    }

    public void displayAllProjects() {
        System.out.println("All Projects:");
        for (Project project : projects) {
            project.displayProjectDetails();
            System.out.println("----------");
        }
    }

    public void displayUserReport(User user) {
        List<Task> userTasks = getTasksByUser(user);
        int completed = 0;
        
        for (Task task : userTasks) {
            if (task.getStatus().equals("DONE")) {
                completed++;
            }
        }
        
        System.out.println("Report for " + user.getName() + ":");
        System.out.println("Total tasks assigned: " + userTasks.size());
        System.out.println("Tasks completed: " + completed);
        System.out.println("Completion rate: " + 
                          (userTasks.size() > 0 ? (completed * 100 / userTasks.size()) + "%" : "N/A"));
    }
}