package Devices;

public class Thermostat implements Device, EcoCapable {
    private boolean on = false;
    private int current = 22;
    private int target = 22;
    private boolean eco = false;

    @Override
    public String name() {
        return "Thermostat";
    }

    @Override
    public void powerOn() {
        on = true;
        System.out.println("[Thermostat] power ON");
    }

    @Override
    public void powerOff() {
        on = false; System.out.println("[Thermostat] power OFF");
    }

    @Override
    public boolean isOn() {
        return on;
    }

    public void increaseTemp() {
        target++;
        System.out.println("[Thermostat] target -> " + target + "°C");
    }

    public void decreaseTemp() {
        target--;
        System.out.println("[Thermostat] target -> " + target + "°C");
    }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Thermostat] skipped (OFF)"); return false; }
        if (current < target) current++;
        else if (current > target) current--;
        System.out.println("[Thermostat] adjusting... " + current + "°C -> " + target + "°C");
        return true;
    }

    @Override
    public void enableEcoMode() {
        eco = true;
        if (target > 24) target = 24;
        if (target < 20) target = 20;
        System.out.println("[Thermostat] Eco mode enabled (" + target + "°C)");
    }


    public void deviceMenu() {

    }


}
