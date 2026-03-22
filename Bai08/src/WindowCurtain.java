class WindowCurtain extends SmartDevice{
    public WindowCurtain(String id, String name) {
        super(id, name);
    }
    
    public void turnOn() {
        isOn = true;
        System.out.println(name + " opened");
    }
    
    public void turnOff() {
        isOn = false;
        System.out.println(name + " closed");
    }
}