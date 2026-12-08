class Radio implements Device {

    private int volume = 0;

    @Override
    public void turnOn() {
        System.out.println("Radio is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Radio is OFF");
    }

    @Override
    public void setVolume(int volume) {
        this.volume = volume;

        System.out.println(
            "Radio volume: " + this.volume
        );
    }
}