public class Main {

    public static void main(String[] args) {

        CharacterFactory factory = new CharacterFactory();

        TextEditor editor = new TextEditor(factory);

        editor.renderCharacter('A', "Arial", 12, "Black", 10, 20);

        editor.renderCharacter('B', "Arial", 12, "Black", 20, 20);

        editor.renderCharacter('A', "Arial", 12, "Black", 30, 20);

        editor.renderCharacter('A', "Arial", 12, "Black", 40, 20);

        editor.renderCharacter('B', "Arial", 12, "Black", 50, 20);

        System.out.println(
            "\nTotal Flyweight objects: " +
            factory.getTotalFlyweights()
        );
    }
}