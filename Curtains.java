package Devices;

import java.util.Scanner;

public class Curtains implements Device {
    private boolean open = false;

    @Override
    public String name() { return "Curtains"; }

    @Override
    public void powerOn() {
        if (!open) {
            openCurtains();
        } else {
            System.out.println("[Curtains] already open");
        }
    }

    @Override
    public void powerOff() {
        if (open) {
            closeCurtains();
        } else {
            System.out.println("[Curtains] already closed");
        }
    }

    @Override
    public boolean isOn() { return open; }

    public void openCurtains() {
        open = true;
        System.out.println("[Curtains] curtains opened");
    }

    public void closeCurtains() {
        open = false;
        System.out.println("[Curtains] curtains closed");
    }

    @Override
    public boolean operate() {
        if (!open) {
            System.out.println("[Curtains] currently closed");
        } else {
            System.out.println("[Curtains] currently open");
        }
        return true;
    }


    public void deviceMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
                \n=== CURTAINS MENU ===
                1. Open curtains
                2. Close curtains
                0. Back
                """);
            System.out.print("Select: ");
            String input = sc.nextLine();

            switch (input) {
                case "1" -> openCurtains();
                case "2" -> closeCurtains();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
