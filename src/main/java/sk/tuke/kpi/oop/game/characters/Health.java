package sk.tuke.kpi.oop.game.characters;

import java.util.ArrayList;
import java.util.List;

public class Health {
    private int value;
    private int maxValue;
    private List<FatigueEffect> fatigueEffects;
    private boolean fatigued;

    public Health(int initialValue, int maxValue) {
        this.value = initialValue;
        this.maxValue = maxValue;
        this.fatigueEffects = new ArrayList<>();
        this.fatigued = false;
    }

    public Health(int initialValue) {
        this(initialValue, initialValue);
    }

    public int getValue() {
        return value;
    }

    public void increase(int amount) {
        value += amount;
        if (value > maxValue) {
            value = maxValue;
        }
    }

    public void decrease(int amount) {
        value -= amount;
        if (value < 0) {
            value = 0;
        }
        checkFatigue();
    }

    public boolean isAlive() {
        return value > 0;
    }

    public void refill(int amount) {
        value += amount;
        if (value > maxValue) {
            value = maxValue;
        }
    }
    public boolean isDead(){
        if(getValue() <= 0){
            return true;
        }else {
            return false;
        }
    }

    public void restore() {
        value = maxValue;
    }

    public void drain(int amount) {
        value -= amount;
        if (value < 0) {
            value = 0;
        }
        checkFatigue();
    }

    public void exhaust() {
        value = 0;
        checkFatigue();
    }

    public void onFatigued(FatigueEffect effect) {
        fatigueEffects.add(effect);
    }

    private void checkFatigue() {
        if (value == 0 && !fatigued) {
            fatigued = true;
            for (FatigueEffect effect : fatigueEffects) {
                effect.apply();
            }
        }
    }

    @FunctionalInterface
    public interface FatigueEffect {
        void apply();
    }
}
