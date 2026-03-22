import java.util.*;
public class SmartHomeSystem {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Hub hub = new Hub();
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i ++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String type = parts[0];
            String id = parts[1];
            String name = parts[2];
            
            SmartDevice device = null;
            switch (type){
                case "L":
                    device = new Light(id,name);
                    break;
                case "AC":
                    device = new AirConditioner(id,name);
                    break;
                case "S":
                    device = new Speaker(id, name);
                    break;
                case "C":
                    device = new WindowCurtain(id, name);
                    break;
            }
            if (device != null) {
                hub.addDevice(device);
                device.turnOn();
            }

        }
        System.out.println();
        hub.turnOffAll();
        
        System.out.println();
        hub.setupWifi();
        
        scanner.close();
    }
    
}
