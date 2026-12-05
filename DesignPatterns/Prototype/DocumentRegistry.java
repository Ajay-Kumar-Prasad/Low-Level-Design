// Prototype Registry - It stores predefined document templates and returns their clones whenever requested.

import java.util.HashMap;
import java.util.Map;

public class DocumentRegistry {

    private final Map<String, Document> prototypes = new HashMap<>();

    // Register a prototype
    public void register(String key, Document document) {
        prototypes.put(key, document);
    }

    // Retrieve a cloned prototype
    public Document get(String key) {

        Document prototype = prototypes.get(key);

        if (prototype == null) {
            throw new IllegalArgumentException(
                    "Unknown document type: " + key
            );
        }

        return prototype.clone();
    }
}