import java.util.ArrayList;
import java.util.Scanner;

// Class representing a Task
class Task {
    private String description;
    private boolean isCompleted;

    // Constructor
    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    // Mark task as completed
    public void complete() {
        isCompleted = true;
    }

    // Check if the task is completed
    public boolean isCompleted() {
        return isCompleted;
    }

    // Get the task description
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description + (isCompleted ? " (Completed)" : " (Pending)");
    }
}

// Class for managing the Task Tracker
class TaskTracker {
    private ArrayList<Task> tasks;

    // Constructor
    public TaskTracker() {
        tasks = new ArrayList<>();
    }

    // Add a new task
    public void addTask(String description) {
        tasks.add(new Task(description));
        System.out.println("Task added: " + description);
    }

    // Mark a task as completed by index
    public void completeTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task index.");
        } else {
            Task task = tasks.get(index);
            task.complete();
            System.out.println("Task completed: " + task.getDescription());
        }
    }

    // List all pending tasks
    public void listPendingTasks() {
        System.out.println("Pending Tasks:");
        boolean foundPending = false;
        for (int i = 0; i < tasks.size(); i++) {
            if (!tasks.get(i).isCompleted()) {
                System.out.println(i + ": " + tasks.get(i).getDescription());
                foundPending = true;
            }
        }
        if (!foundPending) {
            System.out.println("All tasks are completed.");
        }
    }

    // List all tasks with status
    public void listAllTasks() {
        System.out.println("All Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + ": " + tasks.get(i));
        }
    }
}

public class TaskTrackerApp {
    public static void main(String[] args) {
        TaskTracker tracker = new TaskTracker();
        Scanner scanner = new Scanner(System.in);
        String command;

        System.out.println("Task Tracker:");
        System.out.println("Commands: add [task], complete [index], listPending, listAll, exit");

        while (true) {
            System.out.print("Enter command: ");
            command = scanner.nextLine();
            String[] parts = command.split(" ", 2);

            switch (parts[0].toLowerCase()) {
                case "add":
                    if (parts.length == 2) {
                        tracker.addTask(parts[1]);
                    } else {
                        System.out.println("Please provide a task description.");
                    }
                    break;
                case "complete":
                    if (parts.length == 2) {
                        try {
                            int index = Integer.parseInt(parts[1]);
                            tracker.completeTask(index);
                        } catch (NumberFormatException e) {
                            System.out.println("Please provide a valid task index.");
                        }
                    } else {
                        System.out.println("Please provide the task index.");
                    }
                    break;
                case "listpending":
                    tracker.listPendingTasks();
                    break;
                case "listall":
                    tracker.listAllTasks();
                    break;
                case "exit":
                    System.out.println("Exiting Task Tracker...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Unknown command. Try again.");
                    break;
            }
        }
    }
}
