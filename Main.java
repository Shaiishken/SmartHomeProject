package smarthome;
import Decorators.*;
import Devices.*;
import Facade.*;

public class  Main {
    public static void main(String[] args) {
        Device light = new Light();
        Device music = new MusicSystem();
        Device thermostat = new Thermostat();
        Device camera = new SecurityCamera();
        Device curtains = new Curtains();
        Device airconditioner = new AirConditioner();

        light = new RemoteAccessDecorator(new EnergySavingDecorator(new VoiceControlDecorator(light)));
        music = new RemoteAccessDecorator(new EnergySavingDecorator(music));
        thermostat = new EnergySavingDecorator(new RemoteAccessDecorator(thermostat));
        camera = new RemoteAccessDecorator(camera);
        curtains = new RemoteAccessDecorator(new VoiceControlDecorator(curtains));
        airconditioner = new RemoteAccessDecorator(new EnergySavingDecorator(airconditioner));

        AutoSystem autosystem = new AutoSystem(light, music, thermostat, camera, curtains, airconditioner);

        autosystem.interactiveControl();
    }
}
