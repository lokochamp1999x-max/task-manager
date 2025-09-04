package cli;

import model.User;

import java.util.Scanner;

public class MainMenu {
    private Scanner sc = new Scanner(System.in);

    public void showMainMenu() {
        System.out.println("Select command: addUser | listUsers | findByUserId | exit");
        String command = sc.nextLine();
        switch (command) {
            case "addUser" -> addUser();
            case "listUsers" -> System.out.println("List users...");
            case "findByUserId" -> System.out.println("Find user by ID...");
            case "exit" -> System.out.println("Exit from main menu");
            default -> System.out.println("Unknown command");
        }
    }
    public void addUser() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine().trim();

        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = sc.nextLine().trim();
            if (email.contains("@") && !email.isEmpty()) {
                break;
            } else {
                System.out.println("Invalid email. Please try again.");
            }
        }

        User user = new User(null, username, email);
        System.out.println("User successfully added: " + user);
    }
}
