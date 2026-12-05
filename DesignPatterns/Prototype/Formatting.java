// Represents the nested configuration object inside a document.
public class Formatting {

    private String font;
    private int fontSize;
    private String pageSize;

    // Parameterized constructor
    public Formatting(String font, int fontSize, String pageSize) {
        this.font = font;
        this.fontSize = fontSize;
        this.pageSize = pageSize;
    }

    // Copy constructor - creates a new Formatting object using an existing object.
    public Formatting(Formatting other) {
        this.font = other.font;
        this.fontSize = other.fontSize;
        this.pageSize = other.pageSize;
    }

    // Setters
    public void setFont(String font) {
        this.font = font;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    public void setPageSize(String pageSize) {
        this.pageSize = pageSize;
    }

    // Display configuration
    public void display() {
        System.out.println("Font: " + font);
        System.out.println("Font Size: " + fontSize);
        System.out.println("Page Size: " + pageSize);
    }
}