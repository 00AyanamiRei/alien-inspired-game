package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Wrench extends AbstractActor implements Collectible {
    public Wrench() {
        setAnimation(new Animation("sprites/wrench.png", 16, 16));
    }
}
