package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.items.Hammer;
import sk.tuke.kpi.oop.game.items.Wrench;
import sk.tuke.kpi.oop.game.items.FireExtinguisher;

public class FirstSteps implements SceneListener {
    private Ripley player;

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        player = new Ripley();
        scene.addActor(player, 100, 100);

        Hammer hammer = new Hammer();
        Wrench wrench = new Wrench();
        FireExtinguisher extinguisher = new FireExtinguisher();

        player.getBackpack().add(hammer);
        player.getBackpack().add(wrench);
        player.getBackpack().add(extinguisher);

        scene.getGame().pushActorContainer(player.getBackpack());

        KeeperController keeperController = new KeeperController(player);
        scene.getInput().registerListener(keeperController);
    }

    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        player.showRipleyState();
    }
}
