package notesapp;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;

public class FileNoteRepository {

        private final Path folder = Paths.get("notes");

        public FileNoteRepository() throws IOException {
                Files.createDirectories(folder);
        }

        public void saveNote(Note note) throws IOException { // method to save the notes into MD files
                Path file = folder.resolve(note.getTitle() + ".md");

                String text = "# " + note.getTitle() // adds the hash that represents titles in markdown
                                + "\n\n" + note.getContent(); // adds whitepsace before content for readbility

                Files.writeString(file, text);

        }

        // Loads saved Markdown notes from Alpine's notes folder
        public ArrayList<Note> loadNotes() throws IOException {
                ArrayList<Note> notes = new ArrayList<>();

                try (DirectoryStream<Path> files = Files.newDirectoryStream(folder, "*.md")) {
                        for (Path file : files) {
                                String filename = file.getFileName().toString();
                                String title = filename.substring(0, filename.length() - 3);

                                String text = Files.readString(file);
                                int separator = text.indexOf("\n\n");

                                if (separator == -1) {
                                        throw new IOException("Invalid note file: " + filename);

                                }

                                String content = text.substring(separator + 2);

                                notes.add(new Note(title, content));
                        }
                }

                return notes;
        }

        // delete note

        public void deleteNote(Note note) throws IOException {
                Path file = folder.resolve(note.getTitle() + ".md");
                Files.delete(file);
        }

}
