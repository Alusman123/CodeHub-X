import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Display display = new Display();
        boolean running = true;

        System.out.println("Welcome to the Student Management System!");

        while (running) {
            if (!display.isAdminLoggedIn()) {
                // REGULAR USER MODE
                display.displayMainMenu();
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        display.displayInputInfo();
                        break;
                    case 2:
                        display.displayListStudents();
                        break;
                    case 3:
                        display.loginAdmin();
                        break;
                    case 4:
                        System.out.println("Exiting system. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                // LOGGED-IN ADMIN MODE 
                display.displayMenu();
                System.out.print("Enter choice: ");
                int adminChoice = sc.nextInt();
                sc.nextLine();

                switch (adminChoice) {
                    case 1:
                        display.displayInputInfo();
                        break;
                    case 2:
                        display.editStudent();
                        break;
                    case 3:
                        display.displayListStudents();
                        break;
                    case 4:
                        display.displayAllUsersPolymorphic();
                        break;
                    case 5:
                        display.logoutAdmin();
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        sc.close();
    }
}
