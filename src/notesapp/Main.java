
package notesapp;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Display the application banner
        printBanner();

        System.out.println(" =====================================");
        System.out.println(" | Welcome to the peak of notetaking |");
        System.out.println(" =====================================\n");

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        ArrayList<Note> notes = new ArrayList<>();
        // Keep displaying the menu until the user exits
        while (running) {

            displayMenu();

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Please enter the note title: "); //asks the user for the title
    
                    String title = scanner.nextLine();

                    // while loop that keeps on asking the user until the right input is entered
                    while (title.isBlank()) {
                        System.out.println("A note must have a title. Please try again.");
                        System.out.print("Enter note title: ");
                        title = scanner.nextLine();
                    }

                    System.out.println("Please enter the note content: ");
                    String content = scanner.nextLine();

                    System.out.println();
                    System.out.println("Note content: " + content);

                    System.out.println();
                    System.out.println("Title: " + title);
                    System.out.println("Content: " + content);
                    System.out.println();

                    Note newNote = new Note(title, content);
                    notes.add(newNote);

                    System.out.println("All done. Returning to main menu...");

                    break; //break the loop

                case "2":
                    System.out.println();
                    System.out.println("==================");
                    System.out.println("=== Your Notes ===");
                        System.out.println("==================");
                    System.out.println();

                    if (notes.isEmpty()) {
                    System.out.println("No notes created.");
                    System.out.println();
                    System.out.println("You're yet to make your first note with Alpine!");
                    System.out.println("Please create a new note to get started.");
                    }else{
                    System.out.println();

                    for (Note note : notes) {
                        System.out.println("Title: " + note.getTitle());
                        System.out.println("Content: " + note.getContent());
                        System.out.println("-------------------------------");

                    }

                    }
                    System.out.println("that's it...");
                    break;
                case "3":
                    running = false;
                    System.out.println();
                    System.out.println("Farewell.. See you at the summit.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }

            System.out.println();
        }

        // Close Scanner after exiting the loop
        scanner.close();
    }

    private static void printBanner() {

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

    private static void displayMenu() {

        System.out.println("1. Create a new note");
        System.out.println("2. View all notes");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
    }
}
