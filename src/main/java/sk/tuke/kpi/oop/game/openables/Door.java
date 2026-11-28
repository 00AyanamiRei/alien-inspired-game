package sk.tuke.kpi.oop.game.openables;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;

public class Door extends AbstractActor implements Openable, Usable<Actor> {
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class);
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class);
    private boolean open;
    private Animation animation;
    private static final int TILE_SIZE = 16;

    public enum Orientation { VERTICAL, HORIZONTAL }
    private final Orientation orientation;

    public Door(String name, Orientation orientation) {
        super(name);
        this.orientation = orientation;
        setupAnimation();
        this.open = false;
    }

    private void setupAnimation() {
        if (orientation == Orientation.VERTICAL) {
            this.animation = new Animation("sprites/vdoor.png", 16, 32, 0.1f);
        } else {
            this.animation = new Animation("sprites/hdoor.png", 32, 16, 0.1f);
        }
        setAnimation(animation);
        animation.stop();
    }

    @Override
    public void useWith(Actor actor) {
        if (open) {
            close();
        } else {
            open();
        }
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }

    @Override
    public void open() {
        if (open) return;

        animation.setPlayMode(Animation.PlayMode.ONCE);
        animation.play();
        open = true;
        updateTiles(MapTile.Type.CLEAR);

        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(DOOR_OPENED, this);
        }
    }

    @Override
    public void close() {
        if (!open) return;

        animation.setPlayMode(Animation.PlayMode.ONCE_REVERSED);
        animation.play();
        open = false;
        updateTiles(MapTile.Type.WALL);

        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(DOOR_CLOSED, this);
        }
    }

    @Override
    public boolean isOpen() {
        return open;
    }

    private void updateTiles(MapTile.Type type) {
        Scene scene = getScene();
        if (scene == null) return;

        int tileX = getPosX() / TILE_SIZE;
        int tileY = getPosY() / TILE_SIZE;

        scene.getMap().getTile(tileX, tileY).setType(type);
        if (orientation == Orientation.VERTICAL) {
            scene.getMap().getTile(tileX, tileY + 1).setType(type);
        } else {
            scene.getMap().getTile(tileX + 1, tileY).setType(type);
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        updateTiles(open ? MapTile.Type.CLEAR : MapTile.Type.WALL);
    }
}
