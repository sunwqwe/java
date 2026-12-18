package oop;

class Device {
    private final String name;

    Device(String name) {
        this.name = name;
    }

    void show() {
        System.out.println("设备名称：" + name);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Device device = new Device("Laptop");
        device.show();
    }
}
