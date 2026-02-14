import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("\n===== TASK MANAGER MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. Sort Tasks");
            System.out.println("3. Search Task");
            System.out.println("4. Remove Task");
            System.out.println("5. Find Longest Task");
            System.out.println("6. Get Task By Index");
            System.out.println("7. Display Tasks");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter task: ");
                        manager.addTask(scanner.nextLine());
                        break;

                    case 2:
                        manager.sortTasks();
                        break;

                    case 3:
                        System.out.print("Enter task to search: ");
                        manager.searchTask(scanner.nextLine());
                        break;

                    case 4:
                        System.out.print("Enter task to remove: ");
                        manager.removeTask(scanner.nextLine());
                        break;

                    case 5:
                        manager.findLongestTask();
                        break;

                    case 6:
                        System.out.print("Enter index: ");
                        int index = Integer.parseInt(scanner.nextLine());
                        manager.getTaskByIndex(index);
                        break;

                    case 7:
                        manager.displayTasks();
                        break;

                    case 8:
                        System.out.println("Exiting system...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter numbers only!");
            } catch (Exception e) {
                System.out.println("Unexpected error occurred!");
            }
        }
    }
}
