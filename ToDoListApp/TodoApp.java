import java.util.*;

public class TodoApp {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Task  2. View Tasks  3. Mark Done  4. Delete  5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter task: ");
                tasks.add(sc.nextLine());
                System.out.println("Task added!");
            } 
            else if (choice == 2) {
                System.out.println("\nYour Tasks:");
                if (tasks.isEmpty())
                    System.out.println("No tasks yet!");
                else {
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                }
            } 
            else if (choice == 3) {
                System.out.print("Enter task number to mark as done: ");
                int num = sc.nextInt();
                sc.nextLine();
                if (num > 0 && num <= tasks.size()) {
                    String task = tasks.get(num - 1);
                    tasks.set(num - 1, "✔️ " + task);
                    System.out.println("Task marked as done!");
                } else {
                    System.out.println("Invalid number!");
                }
            } 
            else if (choice == 4) {
                System.out.print("Enter task number to delete: ");
                int num = sc.nextInt();
                sc.nextLine();
                if (num > 0 && num <= tasks.size()) {
                    tasks.remove(num - 1);
                    System.out.println("Task deleted!");
                } else {
                    System.out.println("Invalid number!");
                }
            } 
            else if (choice == 5) {
                System.out.println("Exiting... Goodbye!");
                break;
            } 
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}