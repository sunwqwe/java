package oop;

interface Chargeable {
    void charge();

    default void showStatus() {
        System.out.println("设备支持充电");
    }
}

interface Connectable {
    void connect();
}

class Phone implements Chargeable, Connectable {
    @Override
    public void charge() {
        System.out.println("手机正在充电");
    }

    @Override
    public void connect() {
        System.out.println("手机已连接网络");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Phone phone = new Phone();
        Chargeable chargeable = phone;
        chargeable.showStatus();
        chargeable.charge();
        phone.connect();
    }
}
