package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Helicopter extends AbstractActor {
    public Helicopter() {
        Animation helicopterAnimation = new Animation("sprites/heli.png", 64, 64, 0.1f);
        setAnimation(helicopterAnimation);
    }

    public void searchAndDestroy() {
        Scene scene = getScene();
        if (scene == null) return;

        Player player = scene.getFirstActorByType(Player.class);
        if (player == null) return;

        new Loop<>(new Invoke<>(() -> {
            if (intersects(player)) {
                player.setEnergy(player.getEnergy() - 1);
            } else {
                moveTowards(player);
            }
        })).scheduleFor(this);
    }

    private void moveTowards(Player player) {
        int dx = player.getPosX() - getPosX();
        int dy = player.getPosY() - getPosY();
        int step = 1;

        if (dx != 0) {
            setPosition(getPosX() + step * Integer.signum(dx), getPosY());
        }
        if (dy != 0) {
            setPosition(getPosX(), getPosY() + step * Integer.signum(dy));
        }
    }
}
