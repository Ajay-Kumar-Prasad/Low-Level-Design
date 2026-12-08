public class Main {

    public static void main(String[] args) {

        Device tv = new TV();

        Device radio = new Radio();

        // Basic remote controlling TV
        RemoteControl basicRemote =
                new RemoteControl(tv);

        basicRemote.powerOn();

        System.out.println();

        // Advanced remote controlling TV
        AdvancedRemote advancedTVRemote =
                new AdvancedRemote(tv);

        advancedTVRemote.powerOn();
        advancedTVRemote.volumeUp();
        advancedTVRemote.mute();

        System.out.println();

        // Advanced remote controlling Radio
        AdvancedRemote advancedRadioRemote =
                new AdvancedRemote(radio);

        advancedRadioRemote.powerOn();
        advancedRadioRemote.volumeUp();
        advancedRadioRemote.powerOff();
    }
}