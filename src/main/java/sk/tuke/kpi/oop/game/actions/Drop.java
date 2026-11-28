package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Drop<T extends Keeper> extends AbstractAction<T> {
    @Override
    public void execute(float deltaTime) {
        T actor = getActor();
        if (actor == null) {
            setDone(true);
            return;
        }

        Collectible item = actor.getBackpack().peek();
        if (item != null) {
            actor.getBackpack().remove(item);
            actor.getScene().addActor(item, actor.getPosX(), actor.getPosY());
        }
        setDone(true);
    }
}
