package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor implements Switchable, EnergyConsumer {
    private boolean isOn;
    private boolean isPowered;

    public Light() {
        this.isOn = false;
        setAnimation(new Animation("sprites/light_off.png"));
        isPowered = false;
    }

    public void toggle() {
        isOn = !isOn;
        updateAnimation();
    }

    @Override
    public void turnOn() {
        isOn = true;
        updateAnimation();
    }

    @Override
    public void turnOff() {
        isOn = false;
        updateAnimation();
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void setPowered(boolean isPowered) {
        this.isPowered = isPowered;
        updateAnimation();
    }

    private void updateAnimation() {
        if (isOn && isPowered) {
            setAnimation(new Animation("sprites/light_on.png"));
        } else {
            setAnimation(new Animation("sprites/light_off.png"));
        }
    }
}
