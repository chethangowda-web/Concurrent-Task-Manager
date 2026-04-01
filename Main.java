import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        // Create Users
        List<User> users = Arrays.asList(
                new User(1, "Alice", "alice@example.com"),
                new User(2, "Bob", "bob@example.com"),
                new User(3, "Carol", "carol@example.com")
        );

        // Create Tasks
        List<Task> tasks = Arrays.asList(
                new Task(101, "Send Email",
                        "Send confirmation email to new users", users.get(0)),

                new Task(102, "Process Payment",
                        "Validate and charge the customer credit card", users.get(1)),

                new Task(103, "Generate Report",
                        "Generate monthly sales report PDF", users.get(2))
        );

        // Initialize Task Manager
        TaskManager manager = new TaskManager();

        // Add tasks
        for (Task task : tasks) {
            manager.addTask(task);
        }

        // List all tasks
        manager.listAllTasks();

        // Concurrent Execution
        System.out.println("Starting concurrent execution...");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        int[] taskIds = {101, 102, 103};

        for (int id : taskIds) {
            executor.submit(() -> {
                try {
                    manager.executeTask(id);
                } catch (TaskNotFoundException e) {
                    System.out.println("Error executing task " + id + ": " + e.getMessage());
                }
            });
        }

        executor.shutdown();

        // Test Exception Handling
        try {
            manager.getTask(999);
        } catch (TaskNotFoundException e) {
            System.out.println("Expected: " + e.getMessage());
        }
    }
}