
package notesapp;

public class Note {
    public Note(String title, String Content){
        this.title = title;
        this.content = content;
    }
    private String title;   //used private access modifier so the title can only be accessed directly from within the Note class.
    private String content;

}
