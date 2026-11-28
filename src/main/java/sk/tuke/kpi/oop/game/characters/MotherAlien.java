package sk.tuke.kpi.oop.game.characters;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

public class MotherAlien extends Alien {
    public MotherAlien(Behaviour<? super Alien> behaviour) {
        super(2, behaviour);
        this.setHealth(new Health(200));
        setAnimation(new Animation("sprites/mother.png", 112, 162, 0.2f));
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        if (getBehaviour() != null) {
            getBehaviour().setUp(this);
        }
    }
}
