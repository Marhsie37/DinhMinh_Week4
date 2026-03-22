import java.util.*;
class Hub{
    private List<SmartDevice> devices;
    public Hub(){
        devices = new ArrayList<>();

    }
    public void addDevice(SmartDevice device){
        devices.add(device);
    }
    public void turnOffAll(){
        System.out.println("Turn Off All Devices:");
        for (SmartDevice device : devices) {
            if (device.isOn()) {
                device.turnOff();
            } else {
                System.out.println(device.getName() + " is already off");
            }
        }
    }
    public void setupWifi() {
        System.out.println("Setup Wifi:");
        for (SmartDevice device : devices) {
            if (device instanceof IWifiConnectable) {
                ((IWifiConnectable) device).connectToWifi();
            }
        }
    }
}