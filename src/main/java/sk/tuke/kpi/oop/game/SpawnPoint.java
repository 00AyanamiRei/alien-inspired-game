package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class SpawnPoint extends AbstractActor {
    private int remainingAliens;
    private boolean active;
    private Loop<SpawnPoint> spawnLoop;
    private long lastSpawnTime;

    public SpawnPoint(int maxAliens) {
        this.remainingAliens = maxAliens;
        this.active = true;
        this.lastSpawnTime = System.currentTimeMillis();
        setAnimation(new Animation("sprites/spawn.png", 32, 32, 0.1f));
    }

    public SpawnPoint() {
        this(5);
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);
        spawnLoop = new Loop<>(new Invoke<>(this::checkAndSpawnAlien));
        spawnLoop.scheduleFor(this);
    }

    private void checkAndSpawnAlien() {
        if (!active || remainingAliens <= 0) {
            dispose();
            return;
        }

        Scene scene = getScene();
        if (scene == null) return;

        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley == null) return;

        if (this.intersects(ripley) && this.distanceTo(ripley) <= 50) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastSpawnTime >= 3000) {
                spawnAlien();
                lastSpawnTime = currentTime;
            }
        }
    }

    private void spawnAlien() {
        Scene scene = getScene();
        if (scene == null) return;

        Alien alien = new Alien(1, null);
        scene.addActor(alien, getPosX(), getPosY());
        remainingAliens--;
    }

    private double distanceTo(Actor actor) {
        int dx = actor.getPosX() - this.getPosX();
        int dy = actor.getPosY() - this.getPosY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public void dispose() {
        active = false;
        if (spawnLoop != null) {
            spawnLoop = null;
        }
    }
}
