package Chap12;

// Interface declaring common behavior
interface Phone {
    void send();
    void receive();
}

// Samsung implementation
class Samsung implements Phone {
    public void send() {
        System.out.println("Message sending from Samsung");
    }
    public void receive() {
        System.out.println("Message receiving from Samsung");
    }
}

// Huawei implementation
class Huwaeii implements Phone {
    public void send() {
        System.out.println("Message sending from Huwaeii");
    }
    public void receive() {
        System.out.println("Message receiving from Huwaeii");
    }
}

// Demo class
public class Lab1_PhoneDemo {

    // Demonstrates runtime polymorphism
    static void showDemo(Phone phone) {
        phone.send();
        phone.receive();
    }

    public static void main(String[] args) {
        // Phone phone = new Samsung();
        Phone phone = new Huwaeii();

        showDemo(phone);
    }
}
