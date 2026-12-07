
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
                    System.out.println();
                    System.out.println("===================");
                    System.out.println("=== Edit a Note ===");
                    System.out.println("===================");
                    System.out.println();

                    if (notes.isEmpty()) { // mehtod to check if input is empty
                        System.out.println("You currently have no notes available to edit.");
                        System.out.println("Please create a note first if you wish to edit a note.");
                    } else {
                        System.out.println("Select a note to edit:"); //upon succesful input

                        for (int i = 0; i < notes.size(); i++) {
                            System.out.println((i + 1) + ". " + notes.get(i).getTitle()); // get method for title of the orignal note
                                
                        }
                        System.out.print("Please enter the note number you wish to edit: ");
                        String input = scanner.nextLine();


                        try { // start of try catch exception
                            int noteNumber = Integer.parseInt(input); //converts the text entered by the user into an integer

                            if (noteNumber >= 1 && noteNumber <= notes.size()) {
                                Note selectedNote = notes.get(noteNumber - 1);
                                System.out.println("Current note contnts: " + selectedNote.getContent());
                                System.out.print("Enter the new content you wish to add: ");

                                String newContent = scanner.nextLine();

                                selectedNote.setContent(newContent);

                                System.out.println("Your note has been succesfully updated!");

                            }else{
                                System.out.println("Hmm, something went wrong, it seems you've entered an invalid note number. Try again!");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number, try again.");
                        }
                    
                    }

                    System.out.println("\nReturning to main menu...");
                    break;

                case "4":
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
        System.out.println("3. Edit a note");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }
}
