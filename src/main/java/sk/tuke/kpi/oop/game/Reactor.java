package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;

import java.util.HashSet;
import java.util.Set;

public class Reactor extends AbstractActor implements Switchable, Repairable {
    private int temperature;
    private int damage;
    private boolean isRunning;
    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation offAnimation;
    private Light light;
    private Animation extinguishedAnimation;
    private Set<EnergyConsumer> devices;


    public Reactor() {
        normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        offAnimation = new Animation("sprites/reactor.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        extinguishedAnimation = new Animation("sprites/reactor_extinguished.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);

        setAnimation(offAnimation);
        temperature = 0;
        damage = 0;
        isRunning = false;

        devices = new HashSet<>();
    }

    public int getTemperature() {
        return temperature;
    }

    public int getDamage() {
        return damage;
    }

    public void increaseTemperature(int increment) {
        if (!isRunning || increment < 0) return;

        if (damage < 33) {
            temperature += increment;
        } else if (damage < 66) {
            temperature += increment * 1.5;
        } else {
            temperature += increment * 2;
        }

        if (temperature > 2000) {
            damage = Math.min((temperature - 2000) / 40, 100);
        }

        if (temperature >= 6000) {
            damage = 100;
            isRunning = false;
            notifyDevices(false);
            updateAnimation();  // Ensures the animation updates to broken
        } else {
            updateAnimation();
        }
    }


    public void decreaseTemperature(int decrement) {
        if (!isRunning || decrement < 0) return;
        if (damage < 50) {
            temperature -= decrement;
        } else if (damage < 100) {
            temperature -= decrement / 2;
        }
        updateAnimation();
    }


    @Override
    public boolean repair() {
        if (damage > 0 && damage < 100) {  // Only allow repair if damage is below 100
            damage = Math.max(damage - 50, 0);
            temperature = 2000 + damage * 40;
            updateAnimation();
            return true;
        }
        return false;
    }


    public boolean extinguish() {
        temperature = 4000;
        setAnimation(extinguishedAnimation);
        return true;
    }

    public void addLight(Light light) {
        this.light = light;
        addDevice(light);
    }

    public void removeLight(Light light) {
        if (this.light == light) {
            removeDevice(light);
            this.light = null;
        }
    }

    public void addDevice(EnergyConsumer device) {
        if (device != null && !devices.contains(device)) {
            devices.add(device);
            device.setPowered(isRunning);
        }
    }

    public void removeDevice(EnergyConsumer device) {
        if (device != null && devices.contains(device)) {
            device.setPowered(false);
            devices.remove(device);
        }
    }

    @Override
    public void turnOn() {
        if (damage < 100) {
            isRunning = true;
            notifyDevices(true);
            updateAnimation();
        }
    }

    @Override
    public void turnOff() {
        isRunning = false;
        notifyDevices(false);
        updateAnimation();
    }

    private void notifyDevices(boolean powered) {
        for (EnergyConsumer device : devices) {
            device.setPowered(powered);
        }
    }

    @Override
    public boolean isOn() {
        return isRunning;
    }

    private void updateAnimation() {
        if (damage == 100) {
            setAnimation(brokenAnimation);
        } else if (!isRunning) {
            setAnimation(offAnimation);
        } else if (temperature > 4000) {
            setAnimation(hotAnimation);
        } else {
            setAnimation(normalAnimation);
        }
    }


    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);
        new PerpetualReactorHeating(1).scheduleFor(this);
    }
}
