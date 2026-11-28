package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

public class AccessCard extends AbstractActor implements Collectible, Usable<Actor> {
    private Animation animation;

    public AccessCard() {
        this.animation = new Animation("sprites/key.png", 16, 16);
        setAnimation(animation);
    }

    @Override
    public void useWith(Actor actor) {
        if (actor instanceof LockedDoor) {
            ((LockedDoor) actor).unlock();
        }
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }
}
