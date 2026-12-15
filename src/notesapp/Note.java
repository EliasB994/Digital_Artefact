
package notesapp;

public class Note {

    public Note(String title, String content) {
        this.title = title; // constructor
        this.content = content;
    }

    private String title; // used private access modifier so the title can only be accessed directly from
                          // within the Note class.
    private String content;

    // getter for title
    public String getTitle() {
        return title;
    }

    // Getter for content
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}