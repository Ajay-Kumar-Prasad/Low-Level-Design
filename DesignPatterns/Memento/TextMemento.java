class TextMemento {

    private final String content;

    public TextMemento(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}
// The Memento stores the editor's previous content.
// Once created, the snapshot cannot be modified.