package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class FireExtinguisher extends AbstractActor implements Collectible {
    public FireExtinguisher() {
        setAnimation(new Animation("sprites/extinguisher.png", 16, 16));
    }
}
