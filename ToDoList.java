
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

public class ToDoList {

    static ArrayList<String> tasks = new ArrayList<>();

    public static void main(String[] args) {

        loadTasks();

        String choice;

        do {
            choice = JOptionPane.showInputDialog(
                    "TO-DO LIST MANAGER\n"
                            + "1. Add Task\n"
                            + "2. Remove Task\n"
                            + "3. Complete Task\n"
                            + "4. Search Tasks\n"
                            + "5. View Tasks\n"
                            + "6. Save and Exit\n"
                            + "Enter your choice:");

            if (choice == null || choice.equals("6")) {
                saveTasks();
                break;
            }

            if (choice.equals("1")) {
                addTask();
            } else if (choice.equals("2")) {
                removeTask();
            } else if (choice.equals("3")) {
                completeTask();
            } else if (choice.equals("4")) {
                searchTask();
            } else if (choice.equals("5")) {
                viewTasks();
            } else {
                JOptionPane.showMessageDialog(null,
                        "Invalid choice.");
            }

        } while (true);
    }

    // Add a task
    public static void addTask() {
        String task = JOptionPane.showInputDialog("Enter task:");

        if (task != null && !task.trim().isEmpty()) {
            tasks.add("[Pending] " + task.trim());
            JOptionPane.showMessageDialog(null, "Task added.");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid task.");
        }
    }

    // Display all tasks
    public static void viewTasks() {
        JOptionPane.showMessageDialog(null, getTasks());
    }

    // Create a numbered list
    public static String getTasks() {
        String list = "";

        for (int i = 0; i < tasks.size(); i++) {
            list += (i + 1) + ". " + tasks.get(i) + "\n";
        }

        if (tasks.isEmpty()) {
            return "No tasks available.";
        }

        return list;
    }

    // Remove a task
    public static void removeTask() {
        int index = selectTask();

        if (index >= 0) {
            tasks.remove(index);
            JOptionPane.showMessageDialog(null, "Task removed.");
        }
    }

    // Mark a task complete
    public static void completeTask() {
        int index = selectTask();

        if (index >= 0) {
            String task = tasks.get(index);

            tasks.set(index, task.replaceFirst(
                    "^\\[Pending\\]", "[Complete]"));

            JOptionPane.showMessageDialog(null, "Task completed.");
        }
    }

    // Validate the selected task number
    public static int selectTask() {
        String number = JOptionPane.showInputDialog(
                getTasks() + "\nEnter task number:");

        if (number == null) {
            return -1;
        }

        try {
            int index = Integer.parseInt(number.trim()) - 1;

            if (index >= 0 && index < tasks.size()) {
                return index;
            }
        } catch (NumberFormatException e) {
            // Invalid number
        }

        JOptionPane.showMessageDialog(null, "Invalid task number.");
        return -1;
    }

    // Search for a task
    public static void searchTask() {
        String word = JOptionPane.showInputDialog("Search for:");

        if (word == null || word.trim().isEmpty()) {
            return;
        }

        String results = "";

        for (String task : tasks) {
            if (task.toLowerCase().contains(word.trim().toLowerCase())) {
                results += task + "\n";
            }
        }

        if (results.isEmpty()) {
            results = "No matching tasks.";
        }

        JOptionPane.showMessageDialog(null, results);
    }

    // Save tasks to a file
    public static void saveTasks() {
        try (PrintWriter output = new PrintWriter("Tasks.txt")) {

            for (String task : tasks) {
                output.println(task);
            }

            if (output.checkError()) {
                JOptionPane.showMessageDialog(null, "Error saving tasks.");
            } else {
                JOptionPane.showMessageDialog(null, "Tasks saved.");
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving file.");
        }
    }

    // Load previously saved tasks
    public static void loadTasks() {
        File file = new File("Tasks.txt");

        if (file.exists()) {
            try (Scanner input = new Scanner(file)) {

                while (input.hasNextLine()) {
                    String task = input.nextLine();

                    if (task.startsWith("[Pending] ")
                            || task.startsWith("[Complete] ")) {
                        tasks.add(task);
                    }
                }

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error loading file.");
            }
        }
    }
}
