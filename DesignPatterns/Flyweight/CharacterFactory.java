import java.util.HashMap;
import java.util.Map;

class CharacterFactory {

    private Map<String, CharacterFlyweight> cache =
            new HashMap<>();

    public CharacterFlyweight getCharacter(
            char character,
            String font,
            int fontSize,
            String color) {

        String key =
                character + "_" + font + "_" +
                fontSize + "_" + color;

        if (!cache.containsKey(key)) {

            CharacterFlyweight flyweight =
                    new CharacterStyle(
                            character,
                            font,
                            fontSize,
                            color
                    );

            cache.put(key, flyweight);

            System.out.println("Creating new Flyweight: " + key);
        }

        return cache.get(key);
    }

    public int getTotalFlyweights() {
        return cache.size();
    }
}