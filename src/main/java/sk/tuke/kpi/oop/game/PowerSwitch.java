package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.graphics.Color;

public class PowerSwitch extends AbstractActor {
    private Switchable device;

    public PowerSwitch(Switchable device) {
        setAnimation(new Animation("sprites/switch.png"));
        this.device = device;
        updateTint();
    }

    public Switchable getDevice() {
        return device;
    }

    public void switchOn() {
        if (device != null) {
            device.turnOn();
            updateTint();
        }
    }

    public void switchOff() {
        if (device != null) {
            device.turnOff();
            updateTint();
        }
    }

    public void toggle() {
        if (device != null) {
            if (device.isOn()) {
                device.turnOff();
            } else {
                device.turnOn();
            }
            updateTint();
        }
    }

    private void updateTint() {
        if (device != null && device.isOn()) {
            getAnimation().setTint(Color.WHITE);
        } else {
            getAnimation().setTint(Color.GRAY);
        }
    }
}
