abstract class SmartDevice{
    protected String id;
    protected String name;
    protected boolean isOn;
    public SmartDevice(String id, String name){
        this.id = id;
        this.name = name;
        this.isOn = false;

    }
    public abstract void turnOn();
    public abstract void turnOff();
    public String getStatus(){
        return name + " is " + (isOn? "on" : "off");
    }
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public boolean isOn() {
        return isOn;
    }
}