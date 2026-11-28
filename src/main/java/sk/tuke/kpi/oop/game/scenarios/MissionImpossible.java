package sk.tuke.kpi.oop.game.scenarios;

import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Locker;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.AccessCard;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

import java.util.function.Consumer;

public class MissionImpossible implements SceneListener {

    private Disposable movableControllerDisposable;
    private Disposable keeperControllerDisposable;
    private Disposable energyDecreaseLoop;

    @Override
    public void sceneInitialized(Scene scene) {
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley != null) {
            MovableController movableController = new MovableController(ripley);
            KeeperController keeperController = new KeeperController(ripley);
            movableControllerDisposable = scene.getInput().registerListener(movableController);
            keeperControllerDisposable = scene.getInput().registerListener(keeperController);
            scene.getGame().pushActorContainer(ripley.getBackpack());
            scene.follow(ripley);
        }

        scene.getMessageBus().subscribe(Door.DOOR_OPENED, new DoorOpenedListener(scene));

        scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, r -> {
            if (movableControllerDisposable != null) {
                movableControllerDisposable.dispose();
            }
            if (keeperControllerDisposable != null) {
                keeperControllerDisposable.dispose();
            }
        });

        scene.getMessageBus().subscribe(Ventilator.VENTILATOR_REPAIRED, v -> {
            if (energyDecreaseLoop != null) {
                energyDecreaseLoop.dispose();
            }
        });
    }

    @Override
    public void sceneUpdating(Scene scene) {
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley != null) {
            ripley.showRipleyState();
        }
    }

    public static class Factory implements ActorFactory {
        @Override
        public Actor create(String type, String name) {
            switch (name) {
                case "door":
                    return new LockedDoor("locked door", LockedDoor.Orientation.VERTICAL);
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "access card":
                    return new AccessCard();
                case "ventilator":
                    return new Ventilator();
                case "locker":
                    return new Locker();
                default:
                    return null;
            }
        }
    }

    private class DoorOpenedListener implements Consumer<Door> {
        private final Scene scene;

        public DoorOpenedListener(Scene scene) {
            this.scene = scene;
        }

        @Override
        public void accept(Door door) {
            Ripley ripley = scene.getFirstActorByType(Ripley.class);
            if (ripley != null) {
                energyDecreaseLoop = new Loop<>(
                    new ActionSequence<>(
                        new Wait<>(3),
                        new Invoke<>(() -> ripley.decreaseEnergy(1))
                    )
                ).scheduleFor(ripley);
            }
        }
    }
}
