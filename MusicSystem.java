package Devices;

import java.util.Scanner;

public class MusicSystem implements Device,EcoCapable {
    private boolean on = false;
    private boolean playing = false;
    private int volume = 50;
    private int trackIndex = 0;
    private final String[] playlist = {"Lo-Fi Beats", "Jazz Vibes", "Synthwave", "Pop Hits", "Chillhop"};

    @Override
    public String name() { return "Music System"; }

    @Override
    public void powerOn() { on = true; System.out.println("[Music] power ON"); }

    @Override
    public void powerOff() { on = false; playing = false; System.out.println("[Music] power OFF"); }

    @Override
    public boolean isOn() { return on; }

    public void nextTrack() {
        trackIndex = (trackIndex + 1) % playlist.length;
        System.out.println("[Music] next track -> " + playlist[trackIndex]);
    }

    public void prevTrack() {
        trackIndex = (trackIndex - 1 + playlist.length) % playlist.length;
        System.out.println("[Music] previous track -> " + playlist[trackIndex]);
    }

    public void increaseVolume() {
        volume = Math.min(100, volume + 10);
        System.out.println("[Music] volume -> " + volume + "%");
    }

    public void decreaseVolume() {
        volume = Math.max(0, volume - 10);
        System.out.println("[Music] volume -> " + volume + "%");
    }

    public void play() {
        if (on) {
            playing = true;
            System.out.println("[Music] playing \"" + playlist[trackIndex] + "\" at " + volume + "%");
        } else System.out.println("[Music] is OFF!");
    }

    public void stop() {
        playing = false;
        System.out.println("[Music] stopped");
    }

    @Override
    public boolean operate() {
        if (!on) { System.out.println("[Music] skipped (OFF)"); return false; }
        if (playing) System.out.println("[Music] playing " + playlist[trackIndex]);
        return true;
    }

    @Override
    public void enableEcoMode() {
        if (volume > 35) {
            volume = 35;
            System.out.println("[Music] Eco mode: volume limited to 35%");
        } else System.out.println("[Music] already quiet");
    }

    public void deviceMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
                \n=== MUSIC MENU ===
                1. Turn on music
                2. Turn off music
                3. Next track
                4. Previous track
                5. Decrease volume
                6. Increase volume
                7. Eco mode
                0. Back
                """);
            System.out.print("Select: ");
            String input = sc.nextLine();

            switch (input) {
                case "1" -> { powerOn(); play(); }
                case "2" -> { stop(); powerOff(); }
                case "3" -> nextTrack();
                case "4" -> prevTrack();
                case "5" -> decreaseVolume();
                case "6" -> increaseVolume();
                case "7" -> enableEcoMode();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }
            operate();
        }
    }


}
