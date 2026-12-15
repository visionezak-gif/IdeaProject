public class OneBotton {
    private boolean powerState;
    private int press = 1;

    public boolean isOn() {
        return powerState;
    }

    public void autoOffState() {
        press++;

    }

    public int getState() {
        return press;
    }

    public void On() {
        press++;

    }

    public void turnOn() {
        powerState = true;

    }

    public void autoOnState() {
        press++;

    }
}
