class CharacterStyle implements CharacterFlyweight {

    // Intrinsic state
    private final char character;
    private final String font;
    private final int fontSize;
    private final String color;

    public CharacterStyle(
            char character,
            String font,
            int fontSize,
            String color) {

        this.character = character;
        this.font = font;
        this.fontSize = fontSize;
        this.color = color;
    }

    @Override
    public void display(int x, int y) {

        System.out.println(
            "Character: " + character +
            ", Font: " + font +
            ", Size: " + fontSize +
            ", Color: " + color +
            ", Position: (" + x + ", " + y + ")"
        );
    }
}