package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Overlay;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.behaviours.Observing;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.MotherAlien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;

import java.util.Random;

public class EscapeRoom implements SceneListener {
    private Disposable keeperControllerDisposable;
    private Disposable movableControllerDisposable;


    @Override
    public void sceneCreated(@NotNull Scene scene) {
        scene.getMessageBus().subscribe(Door.DOOR_OPENED, door -> {
            if (door.getName().equals("exit door")) {
                endGame(scene);
            }
        });
    }

    private void endGame(Scene scene) {
        Overlay overlay = scene.getOverlay();
        overlay.drawText("Молодець!", 100, 100).showFor(5);
        scene.getGame().stop();
    }

    private void scheduleRandomMovement(Alien alien) {
        Random random = new Random();
        new Loop<>(
            new ActionSequence<>(
                new Wait<>(10),
                new Move<>(Direction.values()[random.nextInt(Direction.values().length)], 10)
            )
        ).scheduleFor((Movable) alien);
    }

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley != null) {
            MovableController movableController = new MovableController(ripley);
            KeeperController keeperController = new KeeperController(ripley);
            movableControllerDisposable = scene.getInput().registerListener(movableController);
            keeperControllerDisposable = scene.getInput().registerListener(keeperController);
            scene.getGame().pushActorContainer(ripley.getBackpack());
            scene.follow(ripley);
        }
    }
    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley != null) {
            ripley.showRipleyState();
        }
    }

    public static class Factory implements ActorFactory {
        @Override
        public Actor create(String type, String name) {
            switch (name) {
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "ammo":
                    return new Ammo();
                case "alien":
                    if (type.equals("running")) {
                        return new Alien(1, new RandomlyMoving());
                    } else if (type.equals("waiting1") || type.equals("waiting2")) {
                        return new Alien(
                            1,
                            new Observing<>(
                                Door.DOOR_OPENED,
                                door -> door.getName().equals("front door") || door.getName().equals("back door"),
                                new RandomlyMoving()
                            )
                        );
                    }
                    break;
                case "alien mother":
                    return new MotherAlien(null);
                case "front door":
                case "back door":
                case "exit door":
                    if (type.equals("vertical") || type.equals("horizontal")) {
                        return new Door("door", Door.Orientation.valueOf(type.toUpperCase()));
                    }
                    break;
                default:
                    return null;
            }
            return null;
        }
    }
}
