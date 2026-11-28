package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Take;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Usable;

public class KeeperController implements KeyboardListener {
    private Keeper keeper;

    public KeeperController(Keeper keeper) {
        this.keeper = keeper;
    }

    @Override
    public void keyPressed(Input.Key key) {
        switch (key) {
            case ENTER:
                handleTakeAction();
                break;
            case BACKSPACE:
                handleDropAction();
                break;
            case S:
                handleShiftAction();
                break;
            case U:
                handleUseAction();
                break;
            case B:
                handleBackpackUseAction();
                break;
            case SPACE:
                handleShootAction();
                break;
            default:
                break;
        }
    }

    private void handleTakeAction() {
        if (keeper != null) {
            new Take<>().scheduleFor(keeper);
        }
    }

    private void handleDropAction() {
        if (keeper != null) {
            new Drop<>().scheduleFor(keeper);
        }
    }

    private void handleShiftAction() {
        if (keeper != null) {
            new Shift<Keeper>().scheduleFor(keeper);
        }
    }

    private void handleUseAction() {
        Scene scene = keeper.getScene();
        if (scene == null) return;

        scene.getActors().stream()
            .filter(keeper::intersects)
            .filter(actor -> actor instanceof Usable<?>)
            .findFirst()
            .ifPresent(actor -> {
                Usable<?> usable = (Usable<?>) actor;
                new Use<>(usable).scheduleForIntersectingWith(keeper);
            });
    }

    private void handleBackpackUseAction() {
        if (keeper.getBackpack().peek() instanceof Usable) {
            Usable<?> item = (Usable<?>) keeper.getBackpack().peek();
            Scene scene = keeper.getScene();
            if (scene == null) return;

            scene.getActors().stream()
                .filter(keeper::intersects)
                .filter(actor -> item.getUsingActorClass().isInstance(actor))
                .findFirst()
                .ifPresent(actor -> new Use<>(item).scheduleForIntersectingWith(actor));
        }
    }

    private void handleShootAction() {
        if (keeper instanceof Ripley) {
            ((Ripley) keeper).shoot();
        }
    }

    public void addedToScene(Scene scene) {
        scene.getInput().registerListener(this);
    }
}
