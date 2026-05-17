import java.util.Scanner;

class Device {

    String deviceName;
    boolean status;

    Device(String deviceName) {
        this.deviceName = deviceName;
        this.status = false;
    }

    void turnOn() {
        status = true;
        System.out.println(deviceName + " is turned ON");
    }

    void turnOff() {
        status = false;
        System.out.println(deviceName + " is turned OFF");
    }

    void displayStatus() {
        System.out.println(deviceName + " Status: " + (status ? "ON" : "OFF"));
    }
}

public class SmartHomeAutomation {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Device light = new Device("Living Room Light");
        Device fan = new Device("Fan");
        Device airConditioner = new Device("Air Conditioner");

        int choice;

        do {

            System.out.println("\n========== SMART HOME AUTOMATION SYSTEM ==========");
            System.out.println("1. Turn ON Light");
            System.out.println("2. Turn OFF Light");
            System.out.println("3. Turn ON Fan");
            System.out.println("4. Turn OFF Fan");
            System.out.println("5. Turn ON Air Conditioner");
            System.out.println("6. Turn OFF Air Conditioner");
            System.out.println("7. Display Device Status");
            System.out.println("8. Simulate Temperature Monitoring");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    light.turnOn();
                    break;

                case 2:
                    light.turnOff();
                    break;

                case 3:
                    fan.turnOn();
                    break;

                case 4:
                    fan.turnOff();
                    break;

                case 5:
                    airConditioner.turnOn();
                    break;

                case 6:
                    airConditioner.turnOff();
                    break;

                case 7:
                    System.out.println("\n----- DEVICE STATUS -----");
                    light.displayStatus();
                    fan.displayStatus();
                    airConditioner.displayStatus();
                    break;

                case 8:
                    monitorTemperature();
                    break;

                case 9:
                    System.out.println("Exiting Smart Home Automation System...");
                    break;

                default:
                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 9);

        sc.close();
    }

    public static void monitorTemperature() {

        System.out.print("Enter current room temperature: ");
        int temperature = sc.nextInt();

        System.out.println("\n----- TEMPERATURE MONITORING -----");

        if (temperature > 30) {
            System.out.println("High temperature detected!");
            System.out.println("Suggestion: Turn ON Air Conditioner.");
        } 
        
        else if (temperature >= 20 && temperature <= 30) {
            System.out.println("Room temperature is Normal.");
        } 
        
        else {
            System.out.println("Low temperature detected!");
            System.out.println("Suggestion: Turn OFF Cooling Devices.");
        }
    }
}