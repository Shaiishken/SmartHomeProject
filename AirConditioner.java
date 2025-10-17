package Devices;
import java.util.Scanner;

public class AirConditioner implements Device,EcoCapable {
    private boolean on = false;
    private int temperature = 20;  // Default temperature
    private boolean ecoMode = false;

    @Override
    public String name() { return "Air Conditioner"; }

    @Override
    public void powerOn() {
        on = true;
        System.out.println("[AC] power ON");
    }

    @Override
    public void powerOff() {
        on = false;
        System.out.println("[AC] power OFF");
    }

    @Override
    public boolean isOn() { return on; }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("[AC] temperature set to " + temperature + "°C");
    }

    public void toggleEcoMode() {
        ecoMode = !ecoMode;
        System.out.println("[AC] Eco mode " + (ecoMode ? "enabled" : "disabled"));
    }

    @Override
    public boolean operate() {
        if (!on) {
            System.out.println("[AC] skipped (OFF)");
            return false;
        }
        System.out.println("[AC] running at " + temperature + "°C" + (ecoMode ? " in Eco mode" : ""));
        return true;
    }

    @Override
    public void enableEcoMode() {
        if (temperature < 24) {
            setTemperature(24);
            System.out.println("[Air Conditioner] Eco mode: temperature reduced to 24°C");
        }
        else System.out.println("[Air Conditioner] already energy efficient");
    }

    public void deviceMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
                \n=== AIR CONDITIONER MENU ===
                1. Turn on AC
                2. Turn off AC
                3. Set temperature
                4. Toggle Eco mode
                0. Back
                """);
            System.out.print("Select: ");
            String input = sc.nextLine();

            switch (input) {
                case "1" -> powerOn();
                case "2" -> powerOff();
                case "3" -> {
                    System.out.print("Enter desired temperature (e.g., 18 to 30): ");
                    int temp = Integer.parseInt(sc.nextLine());
                    setTemperature(temp);
                }
                case "4" -> toggleEcoMode();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }
            operate();
        }
    }


}
