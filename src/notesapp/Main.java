package src.notesapp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        printBanner();
        
        System.out.println("Welcome to the peak of notetaking\n"); {
            displayMenu();
        
        }

    }

    private static void printBanner() { //app banner for TUI
        String banner = """
               _____  .__         .__               
              /  _  \\ |  | ______ |__| ____   ____  
             /  /_\\  \\|  | \\____ \\|  |/    \\_/ __ \\ 
            /    |    \\  |_|  |_> >  |   |  \\  ___/ 
            \\____|__  /____/   __/|__|___|  /\\___  >
                    \\/     |__|           \\/     \\/ 
            """;
        System.out.println(banner);
    }


private static void displayMenu(){
        Scanner scanner = new Scanner(System.in);
            boolean running = true;
           System.out.println("1. Create a new note");
            System.out.println("2. View all notes");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                System.out.println();
                    System.out.print("create note selected: ");
                    String content = scanner.nextLine();
                    Note note = new Note();
                System.out.println();
                    System.out.println("view notes created: " + content);
                    break;
                case "2":
                System.out.println();
                System.out.println("View note selected");
                    break;
                case "3":
                    running = false;
                        System.out.println();
                    System.out.println("Farewell.. See you at the summit.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println(); // empty whitespace print that adds a blank line between menu bits for more readability

            scanner.close();

}
}
