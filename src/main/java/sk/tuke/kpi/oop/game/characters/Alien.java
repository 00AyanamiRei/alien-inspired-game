package sk.tuke.kpi.oop.game.characters;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

public class Alien extends AbstractActor implements Movable, Enemy, Alive {
    private int speed;
    private Health health;
    private Behaviour<? super Alien> behaviour;

    public Alien(){
        super("alien");
        setAnimation(new Animation("sprites/alien.png", 32, 32, 0.1f));
        health = new Health(100);
        speed = 1;
    }

    public Alien(int healthValue, Behaviour<? super Alien> behaviour) {
        super("alien");
        this.health = new Health(healthValue);
        this.behaviour = behaviour;
        setAnimation(new Animation("sprites/alien.png", 32, 32, 0.1f));
        this.speed = 1;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        if (behaviour != null) {
            behaviour.setUp(this);
        }

        new Loop<>(new Action<Actor>() {
            @Override
            public @Nullable Actor getActor() {
                return null;
            }

            @Override
            public void setActor(@Nullable Actor actor) {

            }

            @Override
            public boolean isDone() {
                return false;
            }

            @Override
            public void execute(float deltaTime) {
                getScene().getActors().stream()
                    .filter(actor -> actor instanceof Alive && !(actor instanceof Enemy))
                    .filter(actor -> intersects(actor))
                    .forEach(actor -> drainHealth((Alive) actor));
            }

            @Override
            public void reset() {

            }
        }).scheduleFor(this);

    }

    private void drainHealth(Alive target) {
        target.getHealth().drain(10); // Drain 10 points of health
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public void collidedWithWall() {
        // Handle wall collision
    }

    @Override
    public Health getHealth() {
        return health;
    }

    public void setHealth(Health health) {
        this.health = health;
    }

    public Behaviour<? super Alien> getBehaviour() {
        return behaviour;
    }
}
