class AirConditioner extends SmartDevice implements IWifiConnectable{
    private int temperature;
    public AirConditioner(String id, String name){
        super(id,name);
        this.temperature = 24;
    }
    public void turnOn(){
        isOn = true;
        System.out.println(name + " turned on at " + temperature + "°C");
    }
    public void turnOff(){
        isOn = false;
        System.out.println(name + " turned off");
    }
    public void setTemperature(int temp){
        this.temperature = temp;
        if (isOn) {
            System.out.println(name + " temperature set to " + temperature + "°C");
        }
    }
    public void connectToWifi(){
        System.out.println(name + " connected to wifi");
    }
}