import java.util.ArrayList;
import java.util.List;
// Concrete Prototype.
public class Document implements Prototype<Document> {

    private String title;
    private Formatting formatting;
    private List<String> sections;

    // Parameterized constructor
    public Document(
            String title,
            Formatting formatting,
            List<String> sections) {

        this.title = title;
        this.formatting = formatting;
        this.sections = new ArrayList<>(sections);
    }

    // Copy constructor (Deep Copy)
    public Document(Document other) {

        this.title = other.title;

        // Create independent Formatting object
        this.formatting = new Formatting(other.formatting);

        // Create independent List
        this.sections = new ArrayList<>(other.sections);
    }

    // Prototype cloning method
    @Override
    public Document clone() {
        return new Document(this);
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setFormatting(Formatting formatting) {
        this.formatting = new Formatting(formatting);
    }

    public void addSection(String section) {
        sections.add(section);
    }

    // Display document
    public void display() {

        System.out.println("Title: " + title);

        System.out.println("Formatting:");
        formatting.display();

        System.out.println("Sections: " + sections);

        System.out.println("--------------------------------");
    }
}