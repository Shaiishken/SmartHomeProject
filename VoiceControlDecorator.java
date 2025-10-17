package Decorators;

import Devices.Device;

import java.util.Scanner;

public class VoiceControlDecorator extends DeviceDecorator {
    Scanner scanner = new Scanner(System.in);

    public VoiceControlDecorator(Device inner) {
        super(inner);
    }

    private void processCommand(String command) {
        command = command.trim().toLowerCase();

        switch (command) {
            case "turn on":
            case "on":
                inner.powerOn();
                break;
            case "turn off":
            case "off":
                inner.powerOff();
                break;
            default:
                System.out.println("🎙️ Command not recognized for " + name());
                break;
        }
    }

    @Override
    public boolean operate() {
        System.out.print("Enter voice command ('turn on' or 'turn off'): ");
        String command = scanner.nextLine();
        processCommand(command);


        return super.operate();
    }
}
