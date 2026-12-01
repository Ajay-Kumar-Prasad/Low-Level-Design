public class SingletonDemo {

    public static void main(String[] args) {

        NewConfigurationManager config1 =
                NewConfigurationManager.getInstance();

        NewConfigurationManager config2 =
                NewConfigurationManager.getInstance();

        NewConfigurationManager config3 =
                NewConfigurationManager.getInstance();

        config1.showConfig();

        System.out.println(config1 == config2);
        System.out.println(config2 == config3);
    }
}

// all three variables reference the exact same object in memory.
/*
Problem with this code: Thread unsafe
Two threads can call getInstance simultaneously and create two objects.
This is called race condition.

Sol1: use synchronised
Sol2: Static inner class approach
Sol3: Enum singleton
 */