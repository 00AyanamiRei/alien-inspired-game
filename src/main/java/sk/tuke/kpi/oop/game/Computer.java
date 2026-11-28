package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Computer extends AbstractActor implements EnergyConsumer {
    private boolean isPowered;

    public Computer() {
        Animation normalAnimation = new Animation("sprites/computer.png", 80, 48, 0.2f);
        setAnimation(normalAnimation);
        isPowered = false;
    }

    @Override
    public void setPowered(boolean powered) {
        isPowered = powered;
        if (isPowered) {
            getAnimation().play();
        } else {
            getAnimation().pause();
        }
    }

    public int add(int a, int b) {
        return isPowered ? a + b : 0;
    }

    public float add(float a, float b) {
        return isPowered ? a + b : 0;
    }

    public int sub(int a, int b) {
        return isPowered ? a - b : 0;
    }

    public float sub(float a, float b) {
        return isPowered ? a - b : 0;
    }
}
