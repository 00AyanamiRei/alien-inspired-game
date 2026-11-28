package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.graphics.Overlay;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;

public class Ripley extends AbstractActor implements Movable, Keeper, Alive, sk.tuke.kpi.oop.game.characters.Armed {
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("RIPLEY_DIED", Ripley.class);

    private int speed;
    private int ammo;
    private Backpack backpack;
    private Health health;
    private Firearm firearm;

    public Ripley() {
        super("Ellen");
        this.speed = 2;
        this.ammo = 0;
        this.backpack = new Backpack("Ripley's backpack", 10);
        this.health = new Health(100, 100);
        this.firearm = new Gun(10, 50);
        this.health.onFatigued(() -> {
            Scene scene = getScene();
            if (scene != null) {
                scene.cancelActions(this);
                Animation deathAnimation = new Animation("sprites/player_die.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
                setAnimation(deathAnimation);
                scene.getMessageBus().publish(RIPLEY_DIED, this);
            }
        });
        Animation playerAnimation = new Animation("sprites/player.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(playerAnimation);
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void startedMoving(Direction direction) {
        getAnimation().setRotation(direction.getAngle());
        getAnimation().play();
    }

    @Override
    public void stoppedMoving() {
        getAnimation().pause();
    }

    @Override
    public Health getHealth() {
        return health;
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

    @Override
    public Backpack getBackpack() {
        return backpack;
    }

    public void showRipleyState() {
        Overlay overlay = getScene().getOverlay();
        overlay.drawText("Health: " + health.getValue(), 10, 300).showFor(2);
    }

    public String getState() {
        return "Ripley is alive";
    }

    public void decreaseEnergy(float amount) {
        health.drain((int) amount);
    }

    @Override
    public Firearm getFirearm() {
        return firearm;
    }

    @Override
    public void setFirearm(Firearm weapon) {
        this.firearm = weapon;
    }

    public void shoot() {
        if (firearm != null) {
            firearm.fire();
        }
    }
}
