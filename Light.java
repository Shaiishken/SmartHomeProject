package Devices;

import java.util.Scanner;

public class Light implements Device, EcoCapable {
    private boolean on = false;
    private int brightness = 100;
    private String color = "White";

    @Override
    public String name() { return "Light"; }

    @Override
    public void powerOn() { on = true; System.out.println("[Light] power ON"); }

    @Override
    public void powerOff() { on = false; System.out.println("[Light] power OFF"); }

    @Override
    public boolean isOn() { return on; }

    public void setBrightness(int percent) {
        brightness = Math.max(0, Math.min(100, percent));
        System.out.println("[Light] brightness -> " + brightness + "%");
    }

    public void changeColor(String color) {
        this.color = color;
        System.out.println("[Light] color changed to " + color);
    }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Light] skipped (OFF)"); return false; }
        System.out.println("[Light] glowing " + color + " at " + brightness + "%");
        return true;
    }

    @Override
    public void enableEcoMode() {
        if (brightness > 40) {
            setBrightness(40);
            System.out.println("[Light] Eco mode: brightness reduced to 40%");
        }
        else System.out.println("[Light] already energy efficient");
    }


    public void deviceMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
            \n=== LIGHT MENU ===
            1. Turn on light
            2. Turn off light
            3. Change brightness
            4. Change color
            5. Eco mode
            6. Voice command (e.g., 'turn on' or 'turn off')
            0. Back
            """);
            System.out.print("Select: ");
            String input = sc.nextLine();

            switch (input) {
                case "1" -> powerOn();
                case "2" -> powerOff();
                case "3" -> {
                    System.out.print("Enter brightness (0–100): ");
                    int b = Integer.parseInt(sc.nextLine());
                    setBrightness(b);
                }
                case "4" -> {
                    System.out.print("Enter color (White/Yellow/Blue/...): ");
                    changeColor(sc.nextLine());
                }
                case "5" -> enableEcoMode();
                case "6" -> operate();

                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }
            operate();
        }
    }
}
