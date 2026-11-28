package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class TimeBomb extends AbstractActor {
    private float countdown;
    private boolean activated;
    private boolean exploded;
    private Animation offAnimation;
    private Animation onAnimation;
    private Animation explosionAnimation;

    public TimeBomb(float countdown) {
        this.countdown = countdown;
        this.activated = false;
        this.exploded = false;
        offAnimation = new Animation("sprites/bomb.png", 16, 16, 10);
        onAnimation = new Animation("sprites/bomb_activated.png", 16, 16, 100);
        explosionAnimation = new Animation("sprites/small_explosion.png", 16, 16, 100);
        setAnimation(offAnimation);
    }

    public void activate() {
        this.activated = true;
        updateAnimation();
        new ActionSequence<>(
            new Wait<>(countdown),
            new Invoke<>(this::explode)
        ).scheduleFor(this);
    }

    public boolean isActivated() {
        return activated;
    }

    public boolean hasExploded() {
        return exploded;
    }

    public void explode() {
        setAnimation(explosionAnimation);
        this.exploded = true;
        new When<>(
            () -> getAnimation().getCurrentFrameIndex() == getAnimation().getFrameCount() - 1,
            new Invoke<>(() -> getScene().removeActor(this))
        ).scheduleFor(this);
    }

    private void updateAnimation() {
        if (activated) {
            setAnimation(onAnimation);
        } else {
            setAnimation(offAnimation);
        }
    }
}
