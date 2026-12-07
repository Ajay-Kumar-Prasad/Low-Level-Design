class TextEditor {

    private String content = "";

    public void write(String text) {
        content = text;
    }

    public String getContent() {
        return content;
    }

    // Save current state
    public TextMemento save() {
        return new TextMemento(content);
    }

    // Restore previous state
    public void restore(TextMemento memento) {
        content = memento.getContent();
    }
}
// The TextEditor is our Originator.