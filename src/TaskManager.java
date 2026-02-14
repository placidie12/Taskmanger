import java.util.*;

public class TaskManager {

    private ArrayList<String> arrayTasks;
    private LinkedList<String> linkedTasks;

    public TaskManager() {
        arrayTasks = new ArrayList<>();
        linkedTasks = new LinkedList<>();
    }


    private void validateTask(String task) throws InvalidTaskException {
        if (task == null || task.trim().isEmpty()) {
            throw new InvalidTaskException("Error: Invalid task!");
        }
    }


    public void addTask(String task) {
        try {
            validateTask(task);
            arrayTasks.add(task);
            linkedTasks.add(task);
            System.out.println("Task added: " + task);
        } catch (InvalidTaskException e) {
            System.out.println(e.getMessage());
        }
    }


    public void sortTasks() {
        Collections.sort(arrayTasks);
        Collections.sort(linkedTasks);
        System.out.println("Tasks sorted alphabetically.");
    }


    public void searchTask(String task) {
        try {
            validateTask(task);

            int index = arrayTasks.indexOf(task);
            if (index != -1) {
                System.out.println("Task found at index: " + index);
            } else {
                System.out.println("Task not found.");
            }

        } catch (InvalidTaskException e) {
            System.out.println(e.getMessage());
        }
    }


    public void removeTask(String task) {
        try {
            validateTask(task);

            if (arrayTasks.remove(task)) {
                linkedTasks.remove(task);
                System.out.println("Task removed: " + task);
            } else {
                System.out.println("Task not found.");
            }

        } catch (InvalidTaskException e) {
            System.out.println(e.getMessage());
        }
    }


    public void findLongestTask() {
        if (arrayTasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        String longest = arrayTasks.get(0);

        for (String task : arrayTasks) {
            if (task.length() > longest.length()) {
                longest = task;
            }
        }

        System.out.println("Longest task: " + longest);
    }


    public void getTaskByIndex(int index) {
        try {
            String task = arrayTasks.get(index);
            System.out.println("Task at index " + index + ": " + task);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index!");
        } finally {
            System.out.println("Index operation attempted.");
        }
    }


    public void displayTasks() {
        if (arrayTasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\nAll Tasks:");
        for (int i = 0; i < arrayTasks.size(); i++) {
            System.out.println(i + ". " + arrayTasks.get(i));
        }
    }
}