package day9;


    interface Device {
    void turnOn();
    void turnOff();
}

class Fan implements Device {
    public void turnOn() {
        System.out.println("Fan ON");
    }

    public void turnOff() {
        System.out.println("Fan OFF");
    }
}

class Light implements Device {
    public void turnOn() {
        System.out.println("Light ON");
    }

    public void turnOff() {
        System.out.println("Light OFF");
    }
}

class AirConditioner implements Device {
    public void turnOn() {
        System.out.println("AC ON");
    }

    public void turnOff() {
        System.out.println("AC OFF");
    }
}

public class SmartHome {
    public static void main(String[] args) {
        Device[] devices = {
            new Fan(),
            new Light(),
            new AirConditioner()
        };

        for(Device d : devices) {
            d.turnOn();
            d.turnOff();
        }
    }
}

