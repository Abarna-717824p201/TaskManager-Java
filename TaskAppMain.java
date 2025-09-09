

import java.util.Date;
import java.util.List;

public class TaskAppMain {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        // Create users
        User dev1 = new User("John Doe", "Developer", "john@company.com", "IT");
        User dev2 = new User("Jane Smith", "Developer", "jane@company.com", "IT");
        Manager manager = new Manager("Bob Wilson", "bob@company.com", "Management", 
                                    5, new String[]{"Web App", "Mobile App"});

        // Add users to task manager
        taskManager.addUser(dev1);
        taskManager.addUser(dev2);
        taskManager.addUser(manager);

        // Create projects
        Date projectDeadline = new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000); // 30 days from now
        Project webAppProject = new Project("Web Application", "Company website redesign", projectDeadline);
        Project mobileAppProject = new Project("Mobile App", "iOS and Android app development", projectDeadline);

        taskManager.addProject(webAppProject);
        taskManager.addProject(mobileAppProject);

        // Add team members to projects
        webAppProject.addTeamMember(dev1);
        webAppProject.addTeamMember(dev2);
        webAppProject.addTeamMember(manager);

        mobileAppProject.addTeamMember(dev1);
        mobileAppProject.addTeamMember(manager);

        // Create tasks
        taskManager.createTask("Design Homepage", "Create responsive homepage design", webAppProject);
        taskManager.createTask("Implement Backend", "Develop REST API endpoints", webAppProject);
        taskManager.createTask("iOS App Development", "Build iOS version of the app", mobileAppProject);
        taskManager.createTask("Android App Development", "Build Android version of the app", mobileAppProject);

        // Get all tasks
        List<Task> allTasks = webAppProject.getTasks();
        allTasks.addAll(mobileAppProject.getTasks());

        // Assign tasks using method overloading
        taskManager.assignTask(allTasks.get(0), dev1); // Without deadline
        Date taskDeadline = new Date(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000); // 7 days
        taskManager.assignTask(allTasks.get(1), dev2, taskDeadline); // With deadline
        
        // Manager assigning tasks (polymorphism)
        User managerRef = manager; // Polymorphism: User reference to Manager object
        if (managerRef instanceof Manager) {
            ((Manager) managerRef).assignTask(allTasks.get(2), dev1);
            ((Manager) managerRef).assignTask(allTasks.get(3), dev2);
        }

        // Update task status
        taskManager.updateTaskStatus(allTasks.get(0), "IN PROGRESS");
        taskManager.updateTaskStatus(allTasks.get(1), "TODO");
        taskManager.updateTaskStatus(allTasks.get(2), "DONE");
        taskManager.updateTaskStatus(allTasks.get(3), "IN PROGRESS");

        // Demonstrate polymorphism by handling different user types
        System.out.println("\n=== Polymorphism Demonstration ===");
        User[] users = {dev1, dev2, manager};
        for (User user : users) {
            user.workOnTask(allTasks.get(0)); // All users can work on task
            user.displayDetails(); // Method overriding for Manager
            System.out.println("----------");
        }

        // Display all projects and tasks
        System.out.println("\n=== All Projects ===");
        taskManager.displayAllProjects();

        // Display tasks per project
        System.out.println("\n=== Tasks for Web Application Project ===");
        webAppProject.listAllTasks();

        System.out.println("\n=== Tasks for Mobile App Project ===");
        mobileAppProject.listAllTasks();

        // Show reports
        System.out.println("\n=== User Reports ===");
        for (User user : taskManager.getAllUsers()) {
            taskManager.displayUserReport(user);
            System.out.println("----------");
        }

        // Demonstrate method overloading in search
        System.out.println("\n=== Tasks by Status ===");
        List<Task> inProgressTasks = taskManager.getTasksByStatus("IN PROGRESS");
        System.out.println("Tasks in progress:");
        for (Task task : inProgressTasks) {
            task.displayTask();
        }
    }
}