class AdvancedRemote extends RemoteControl {

    public AdvancedRemote(Device device) {
        super(device);
    }

    public void volumeUp() {
        device.setVolume(50);
    }

    public void mute() {
        device.setVolume(0);
    }
}