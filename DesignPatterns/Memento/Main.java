public class Main {

    public static void main(String[] args) {

        TextEditor editor = new TextEditor();

        History history = new History();

        // First state
        editor.write("Hello");
        history.save(editor.save());

        // Second state
        editor.write("Hello World");
        history.save(editor.save());

        // Third state
        editor.write("Hello World!!!");

        System.out.println("Current: " + editor.getContent());

        // Undo
        editor.restore(history.undo());

        System.out.println("After Undo: " + editor.getContent());

        // Undo again
        editor.restore(history.undo());

        System.out.println("After Undo: " + editor.getContent());
    }
}