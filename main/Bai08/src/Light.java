class Light extends SmartDevice{
    private int brightness;
    public Light(String id, String name){
        super(id,name);
        this.brightness = 50;
    }
    public void turnOn(){
        isOn = true;
        System.out.println(name + " turned on with brightness " + brightness + "%");
    }
    public void turnOff() {
        isOn = false;
        System.out.println(name + " turned off");
    }
    public void adjustBrightness(int level){
        if (level >= 0 && level <= 100) {
            this.brightness = level;
            if (isOn){
                System.out.println(name + " brightness adjusted to " + brightness + "%");
            }
        }
    }
}