class Speaker extends SmartDevice implements IWifiConnectable{
    private int volume;
    public Speaker(String id, String name){
        super(id,name);
        this.volume = 50;
    }
    public void turnOn() {
        isOn = true;
        System.out.println(name + " turned on with volume " + volume + "%");
    }
    
    public void turnOff() {
        isOn = false;
        System.out.println(name + " turned off");
    }
    
    public void adjustVolume(int level) {
        if (level >= 0 && level <= 100) {
            this.volume = level;
            if (isOn) {
                System.out.println(name + " volume adjusted to " + volume + "%");
            }
        }
    }
    public void connectToWifi() {
        System.out.println(name + " connected to wifi");
    }
}