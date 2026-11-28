package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;

public abstract class BreakableTool<A extends Actor> extends AbstractActor implements Usable<A> {
    private int remainingUses;

    public BreakableTool(int remainingUses) {
        this.remainingUses = remainingUses;
    }

    public int getRemainingUses() {
        return remainingUses;
    }

    @Override
    public void useWith(A actor) {
        if (actor == null) {
            throw new IllegalArgumentException("Actor cannot be null");
        }
        remainingUses--;
        if (remainingUses == 0) {
            getScene().removeActor(this);
        }
    }

    public void setRemainingUses(int uses) {
        this.remainingUses = uses;
    }
}
