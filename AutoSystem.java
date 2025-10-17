package Facade;

import Decorators.*;
import Devices.*;

import java.util.Scanner;

public class AutoSystem {
    private final Device light;
    private final Device music;
    private final Device thermostat;
    private final Device camera;
    private final Device curtains;
    private final Device airconditioner;

    public AutoSystem(Device light, Device music, Device thermostat, Device camera, Device curtains, Device airconditioner) {
        this.light = light;
        this.music = music;
        this.thermostat = thermostat;
        this.camera = camera;
        this.curtains = curtains;
        this.airconditioner = airconditioner;
    }

    public void interactiveControl() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
                \n=== SMART HOME ===
                1. Control Light
                2. Control Music
                3. Control Thermostat
                4. Control Camera
                5. Control Curtains
                6. Control Air Conditioner
                7. Enter Voice Command
                8. Party Mode
                9. Night Mode
                10. Away Mode
                0. Exit
                """);
            System.out.print("Select an option: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("turn on") || input.equalsIgnoreCase("turn off")) {
                processVoiceCommand(input);  // Process voice command directly
            } else {
                switch (input) {
                    case "1" -> ((Light) unwrap(light)).deviceMenu();
                    case "2" -> ((MusicSystem) unwrap(music)).deviceMenu();
                    case "3" -> ((Thermostat) unwrap(thermostat)).deviceMenu();
                    case "4" -> ((SecurityCamera) unwrap(camera)).deviceMenu();
                    case "5" -> ((Curtains) unwrap(curtains)).deviceMenu();
                    case "6" -> ((AirConditioner) unwrap(airconditioner)).deviceMenu();
                    case "7" -> {
                        System.out.print("Enter voice command ('turn on' or 'turn off'): ");
                        String voiceCommand = sc.nextLine();
                        processVoiceCommand(voiceCommand);  // Process the voice command entered by the user
                    }
                    case "8" -> activatePartyMode();  // Party mode activated
                    case "9" -> activateNightMode();  // Night mode activated
                    case "10" -> activateAwayMode();  // Away mode activated
                    case "0" -> {
                        System.out.println("Exiting the system...");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            }
        }
    }

    private void processVoiceCommand(String command) {
        command = command.trim().toLowerCase();
        if (command.equals("turn on")) {
            light.powerOn();
            System.out.println("Light turned ON");
        } else if (command.equals("turn off")) {
            light.powerOff();
            System.out.println("Light turned OFF");
        }
    }

    private void activatePartyMode() {
        System.out.println("Activating Party Mode...");
        light.powerOn();
        if (light instanceof Light) {
            ((Light) light).setBrightness(100);
        }
        music.powerOn();
        if(music instanceof MusicSystem){
            ((MusicSystem) music).play();
            ((MusicSystem) music).setVolume(100);
        }
        music.play();
        music.setVolume(100);
        thermostat.setTemperature(22);
        curtains.powerOff();
        airconditioner.setTemperature(20);
    }

    private void activateNightMode() {
        System.out.println("Activating Night Mode...");
        light.powerOn();
        if (light instanceof Light) {
            ((Light) light).setBrightness(10);
        }
        music.powerOff();
        thermostat.setTemperature(18);
        camera.powerOn();
        curtains.powerOff();
        airconditioner.setTemperature(22);
    }

    private void activateAwayMode() {
        System.out.println("Activating Away Mode...");
        light.powerOff();  // Lights are turned off when away
        music.powerOff();
        thermostat.setTemperature(15);  // Energy-saving temperature
        camera.powerOn();
        curtains.powerOff();
        airconditioner.powerOff();  // Air conditioner turned off while away
    }


    private Device unwrap(Device d) {
        while (d instanceof DeviceDecorator dec) d = dec.inner;
        return d;
    }
}
