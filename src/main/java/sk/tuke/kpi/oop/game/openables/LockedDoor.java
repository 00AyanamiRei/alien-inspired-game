package sk.tuke.kpi.oop.game.openables;

import sk.tuke.kpi.gamelib.Actor;

public class LockedDoor extends Door {
    private boolean locked;

    public LockedDoor(String name, Orientation orientation) {
        super(name, orientation);
        this.locked = true;
    }

    public void lock() {
        if (!locked) {
            locked = true;
            close();
        }
    }

    public void unlock() {
        if (locked) {
            locked = false;
            open();
        }
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public void useWith(Actor actor) {
        if (!locked) {
            super.useWith(actor);
        }
    }
}
