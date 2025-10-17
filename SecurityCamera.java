package Devices;

import java.util.Scanner;

public class SecurityCamera implements Device {
    private boolean on = false;
    private boolean recording = false;
    private boolean motionDetection = false;

    @Override
    public String name() { return "Security Camera"; }

    @Override
    public void powerOn() {
        on = true;
        System.out.println("[Camera] power ON");
    }

    @Override
    public void powerOff() {
        on = false;
        recording = false;
        motionDetection = false;
        System.out.println("[Camera] power OFF");
    }

    @Override
    public boolean isOn() { return on; }

    public void arm() {
        if (on) {
            recording = true;
            System.out.println("[Camera] armed (recording)");
        } else {
            System.out.println("[Camera] cannot arm — camera is OFF!");
        }
    }

    public void disarm() {
        if (recording) {
            recording = false;
            System.out.println("[Camera] disarmed (stopped recording)");
        } else {
            System.out.println("[Camera] was not recording");
        }
    }

    public void enableMotionDetection() {
        if (!on) {
            System.out.println("[Camera] cannot enable motion detection — camera is OFF!");
            return;
        }
        motionDetection = true;
        System.out.println("[Camera] Motion detection ENABLED");
    }

    public void disableMotionDetection() {
        motionDetection = false;
        System.out.println("[Camera] Motion detection DISABLED");
    }

    @Override
    public boolean operate() {
        if (!on) {
            System.out.println("[Camera] skipped (OFF)");
            return false;
        }

        System.out.println("[Camera] status: " +
                (recording ? "Recording" : "Idle") +
                (motionDetection ? " | Motion Detection ON" : ""));
        return true;
    }


    public void deviceMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
                \n=== CAMERA MENU ===
                1. Turn on camera
                2. Turn off camera
                3. Start recording
                4. Stop recording
                5. Enable motion detection
                6. Disable motion detection
                0. Back
                """);
            System.out.print("Select: ");
            String input = sc.nextLine();

            switch (input) {
                case "1" -> powerOn();
                case "2" -> powerOff();
                case "3" -> arm();
                case "4" -> disarm();
                case "5" -> enableMotionDetection();
                case "6" -> disableMotionDetection();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }

            operate();
        }
    }
}
