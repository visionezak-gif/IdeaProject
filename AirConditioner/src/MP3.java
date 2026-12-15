public class MP3 {
    private boolean powerState;
    private boolean musicPlayer;
    private int currentSong;
    private int currentVolume;
    public boolean isOn() {
        return powerState;
    }

    public void turnOn() {
        powerState = true;
    }

    public void turnOff() {
        powerState = false;
    }


    public boolean startSong() {
        return musicPlayer;
    }


    public void playSong() {
        musicPlayer = true;

    }

    public int getCurrentSong() {
        return currentSong;
    }

    public void nextSong() {
        currentSong += 1;

    }

    public void previousSong() {
        currentSong -= 1;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void increaseVolume() {
        currentVolume += 1;
    }

    public void reduceVolume() {
        currentVolume -= 1;


    }
}
