package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.oop.game.items.Mjolnir;
import sk.tuke.kpi.oop.game.items.Usable;

public class Locker extends AbstractActor implements Usable<Actor> {
    private Animation animation;
    private boolean used;

    public Locker() {
        this.animation = new Animation("sprites/locker.png", 16, 16);
        setAnimation(animation);
        this.used = false;
    }

    @Override
    public void useWith(Actor actor) {
        if (!used) {
            Mjolnir hammer = new Mjolnir();
            getScene().addActor(hammer, getPosX(), getPosY());
            used = true;
        }
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }
}
