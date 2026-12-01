public class WithoutSingletonDemo {

    public static void main(String[] args) {

        ConfigurationManager config1 =
                new ConfigurationManager();

        ConfigurationManager config2 =
                new ConfigurationManager();

        ConfigurationManager config3 =
                new ConfigurationManager();

        config1.showConfig();
        config2.showConfig();
        config3.showConfig();
    }
}

/*
We created three separate objects.
For a component that should have one shared instance, this is unnecessary.
 */