package notesapp;

import java.io.IOException;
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

        FileNoteRepository repository;
        ArrayList<Note> notes;

        try {
            repository = new FileNoteRepository();
            notes = repository.loadNotes();

            System.out.println(notes.size() + " saved notes loaded.");
        } catch (Exception e) {
            System.out.println("ERROR: unable to load notes: " + e.getMessage());
            scanner.close();
            return;
        }
        // Keep displaying the menu until the user exits
        while (running) {

            displayMenu();

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Please enter the note title: "); // asks the user for the title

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
                    try {
                        repository.saveNote(newNote);
                        notes.add(newNote);

                        System.out.println("Your note was saved succesfully");

                    } catch (IOException e) {
                        System.out.println("There was an error while trying to save your note: " + e.getMessage());
                    }

                    System.out.println("All done. Returning to main menu...");

                    break;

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
                    } else {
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
                        System.out.println("Select a note to edit:"); // upon succesful input

                        for (int i = 0; i < notes.size(); i++) {
                            System.out.println((i + 1) + ". " + notes.get(i).getTitle()); // get method for title of the
                                                                                          // orignal note

                        }
                        System.out.print("Please enter the note number you wish to edit: ");
                        String input = scanner.nextLine();

                        try { // start of try catch exception
                            int noteNumber = Integer.parseInt(input); // converts the text entered by the user into an
                                                                      // integer

                            if (noteNumber >= 1 && noteNumber <= notes.size()) {
                                Note selectedNote = notes.get(noteNumber - 1);
                                System.out.println("Current note contents: " + selectedNote.getContent());
                                System.out.print("\n1. Add something new to the existing content");
                                System.out.println("\n2. Replace the current contents");
                                System.out.print("Please choose an option: ");
                                String editChoice = scanner.nextLine();

                                String oldContent = selectedNote.getContent();
                                String updatedContent;

                                if (editChoice.equals("1")) {

                                    System.out.print("/nPlease enter the additional content you wish to add");
                                    System.out.println("it will appear in a line below your current content:");
                                    String additionalContent = scanner.nextLine();

                                    updatedContent = oldContent + "\n" + additionalContent;

                                } else if (editChoice.equals("2")) {
                                    System.out.print(
                                            "/nPlease enter the new content you wish to overwrite your current one with: ");
                                    updatedContent = scanner.nextLine();

                                } else {
                                    System.out.println(
                                            "\nHmm, something went wrong, it seems you've entered an invalid note number. Try again!");
                                    break;

                                }

                                // Update the note
                                selectedNote.setContent(updatedContent);
                                // Save the changes to the md file
                                try {
                                    repository.saveNote(selectedNote);
                                    System.out.println("Your note has successfully been updated and saved!");

                                } catch (IOException e) {
                                    selectedNote.setContent(oldContent);
                                    System.out.println("Error saving: " + e.getMessage());
                                }

                            } else {
                                System.out.println("Invalid note number. Please try again.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid note number. Please enter a valid note number and try again.");
                        }
                        break;
                    }
                case "4":
                    System.out.println();
                    System.out.println("===================");
                    System.out.println("=== Delete Note ===");
                    System.out.println("===================");

                    if (notes.isEmpty()) {
                        System.out.println("You have no notes to delete");
                        System.out.println("Please create a new note beforehand if you wish to delete one");

                    } else {
                        System.out.println("Please select the note you wish to delete");

                        // for loop that displays each notes stored with a labelled number
                        for (int i = 0; i < notes.size(); i++) {
                            System.out.println((i + 1) + ". " + notes.get(i).getTitle());
                        }

                        System.out.print("Please enter the note number you wish to delete: ");
                        String input = scanner.nextLine();

                        // start of my try block for the input validation
                        try {
                            int noteNumber = Integer.parseInt(input);
                            if (noteNumber >= 1 && noteNumber <= notes.size()) {

                                // get the note the user has selected
                                Note selectedNote = notes.get(noteNumber - 1);

                                // quick confirmation to check if the user is sure before deletion
                                System.out.print("Are you sure you want to delete the following note?: '"
                                        + selectedNote.getTitle() + "'? (y/n): ");

                                String userConfirmation = scanner.nextLine();

                                if (userConfirmation.equalsIgnoreCase("y")) {

                                    try {
                                        repository.deleteNote(selectedNote);
                                        notes.remove(noteNumber - 1);
                                        System.out.println("Your note has been neutralised");
                                    } catch (IOException e) {
                                        System.out.println("We ran into an issue deleting the note: " + e.getMessage());
                                    }

                                } else {
                                    System.out.println(
                                            "DELETION CANCELLED. ABORTING MISSION. Returning to the main menu...");
                                }

                            } else { // else statement, basic input validation
                                System.out
                                        .println("Invalid note number. Please enter a valid note number and try again");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println(
                                    "\nSomething went wrong. Please ensure you have actually entered a number or maybe enter a valid number.");
                        }
                    }

                    System.out.println("\nAll done, returning to the main menu...");
                    break;

                case "5":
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
        System.out.println("4. Delete a note");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }
}
