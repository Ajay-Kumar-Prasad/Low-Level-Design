import java.util.Stack;

class History {

    private Stack<TextMemento> history = new Stack<>();

    public void save(TextMemento memento) {
        history.push(memento);
    }

    public TextMemento undo() {

        if (history.isEmpty()) {
            return null;
        }

        return history.pop();
    }
}