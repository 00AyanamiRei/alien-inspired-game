package sk.tuke.kpi.oop.game.behaviours;

import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.Random;

public class RandomlyMoving implements Behaviour<Movable> {
    private Random random = new Random();

    @Override
    public void setUp(Movable actor) {
        if (actor == null) return;

        new ActionSequence<>(
            new Move<>(Direction.values()[random.nextInt(Direction.values().length)], 1),
            new Wait<>(random.nextFloat() + 0.5f)
        ).scheduleFor(actor);
    }
}
