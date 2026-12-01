/*
Singleton Pattern:
A private constructor so other classes cannot create objects using new.
A static instance variable to store the single object.
A public static method to provide access to that object.
 */

public class NewConfigurationManager {

    // Single instance
    private static NewConfigurationManager instance;

    // Private constructor
    private NewConfigurationManager() {
        System.out.println("Configuration Manager Created");
    }

    // Global access point
    public static NewConfigurationManager getInstance() {
        // lazy initialization
        if (instance == null) {
            instance = new NewConfigurationManager();
        }

        return instance;
    }

    public void showConfig() {
        System.out.println("Database: PostgreSQL");
    }
}