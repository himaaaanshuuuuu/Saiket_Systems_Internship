import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task3_ToDoListApplication {

    static class Task {
        private String title;
        private boolean completed;

        public Task(String title) {
            this.title = title;
            this.completed = false;
        }

        public void markComplete() {
            this.completed = true;
        }

        public String getTitle() {
            return title;
        }

        public boolean isCompleted() {
            return completed;
        }

        @Override
        public String toString() {
            return (completed ? "[X] " : "[ ] ") + title;
        }
    }

    static class TaskManager {
        private List<Task> tasks = new ArrayList<>();

        public void addTask(String title) {
            tasks.add(new Task(title));
            System.out.println("Task added: \"" + title + "\"");
        }

        public void markTaskComplete(int index) {
            if (index < 0 || index >= tasks.size()) {
                throw new IndexOutOfBoundsException("Invalid task number.");
            }
            tasks.get(index).markComplete();
            System.out.println("Marked as complete: \"" + tasks.get(index).getTitle() + "\"");
        }

        public void removeTask(int index) {
            if (index < 0 || index >= tasks.size()) {
                throw new IndexOutOfBoundsException("Invalid task number.");
            }
            Task removed = tasks.remove(index);
            System.out.println("Removed task: \"" + removed.getTitle() + "\"");
        }

        public void displayTasks() {
            if (tasks.isEmpty()) {
                System.out.println("No tasks yet. Add one to get started!");
                return;
            }
            System.out.println("\nYour Tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        boolean running = true;

        
        System.out.println("          To-Do List Application");
        

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Complete");
            System.out.println("3. Remove Task");
            System.out.println("4. View Tasks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            String input = sc.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        System.out.print("Enter task title: ");
                        String title = sc.nextLine().trim();
                        if (title.isEmpty()) {
                            System.out.println("Task title cannot be empty.");
                        } else {
                            manager.addTask(title);
                        }
                        break;

                    case 2:
                        manager.displayTasks();
                        System.out.print("Enter task number to mark as complete: ");
                        int completeIndex = Integer.parseInt(sc.nextLine().trim()) - 1;
                        manager.markTaskComplete(completeIndex);
                        break;

                    case 3:
                        manager.displayTasks();
                        System.out.print("Enter task number to remove: ");
                        int removeIndex = Integer.parseInt(sc.nextLine().trim()) - 1;
                        manager.removeTask(removeIndex);
                        break;

                    case 4:
                        manager.displayTasks();
                        break;

                    case 5:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice! Please select between 1 and 5.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        System.out.println("\nThank you for using the To-Do List Application!");
        sc.close();
    }
}
