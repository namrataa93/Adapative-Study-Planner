import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudyPlanner planner = new StudyPlanner();
        Scheduler scheduler = new Scheduler();

        while (true) {

            System.out.println("\n--- Intelligent Study Planner ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Arrange Tasks by Deadline");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter deadline (YYYY-MM-DD): ");
                    String dateInput = sc.nextLine();

                    LocalDate deadline = LocalDate.parse(dateInput);

                    planner.addTask(new Task(title, deadline));

                    break;

                case 2:

                    planner.showTasks();

                    break;

                case 3:

                    planner.showTasks();

                    System.out.print("Enter task number: ");

                    int index = sc.nextInt();

                    planner.markTaskCompleted(index);

                    break;

                case 4:

                    scheduler.adjustSchedule(planner.getTasks());

                    System.out.println("Schedule updated!");

                    break;

                case 5:

                    System.out.println("Exiting Program...");

                    sc.close();

                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}