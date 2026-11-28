package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.messages.Topic;

public class Ventilator extends AbstractActor implements Repairable {
    public static final Topic<Ventilator> VENTILATOR_REPAIRED = Topic.create("VENTILATOR_REPAIRED", Ventilator.class);
    private Animation animation;

    public Ventilator() {
        this.animation = new Animation("sprites/fan.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        animation.stop();
    }

    @Override
    public boolean repair() {
        animation.play();
        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(VENTILATOR_REPAIRED, this);
        }
        return true;
    }
}
