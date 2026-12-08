class TextEditor {

    private CharacterFactory factory;

    public TextEditor(CharacterFactory factory) {
        this.factory = factory;
    }

    public void renderCharacter(
            char character,
            String font,
            int size,
            String color,
            int x,
            int y) {

        CharacterFlyweight flyweight =
                factory.getCharacter(
                        character,
                        font,
                        size,
                        color
                );

        flyweight.display(x, y);
    }
}