package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.gamelib.framework.Scenario;
import sk.tuke.kpi.oop.game.items.Hammer;

public class Gameplay extends Scenario {

    @Override
    public void setupPlay(Scene scene) {
    }

    private void setupReactorAndCooler(Scene scene) {
        Reactor reactor = new Reactor();
        scene.addActor(reactor, 64, 64);
        reactor.turnOn();

        Cooler cooler = new Cooler(reactor);
        scene.addActor(cooler, 100, 100);

        new ActionSequence<>(
            new Wait<>(5),
            new Invoke<>(cooler::turnOn)
        ).scheduleFor(cooler);

        Hammer hammer = new Hammer();
        scene.addActor(hammer, 150, 150);

        new When<>(
            () -> reactor.getTemperature() >= 3000,
            new Invoke<>(() -> reactor.repair())
        ).scheduleFor(reactor);
    }

    private void setupHelicopterAndPlayer(Scene scene) {
        Helicopter helicopter = new Helicopter();
        scene.addActor(helicopter, 300, 300);
        new Invoke<>(helicopter::searchAndDestroy).scheduleFor(helicopter);
    }

    private void testTimeBomb(Scene scene) {
        TimeBomb timeBomb = new TimeBomb(1.0f);
        scene.addActor(timeBomb, 100, 100);

        timeBomb.activate();
        if (timeBomb.isActivated()) {
            System.out.println("TimeBomb activation test passed");
        } else {
            System.out.println("TimeBomb activation test failed");
        }

        new ActionSequence<>(
            new Wait<>(1.0f),
            new Invoke<>(() -> {
                if (getActorByName(scene, "TimeBomb") == null) {
                    System.out.println("TimeBomb explosion test passed");
                } else {
                    System.out.println("TimeBomb explosion test failed");
                }
            })
        ).scheduleFor(timeBomb);
    }

    private void testChainBomb(Scene scene) {
        ChainBomb chainBomb1 = new ChainBomb(1.0f);
        ChainBomb chainBomb2 = new ChainBomb(1.0f);
        scene.addActor(chainBomb1, 100, 100);
        scene.addActor(chainBomb2, 120, 120);

        chainBomb1.activate();
        new ActionSequence<>(
            new Wait<>(1.0f),
            new Invoke<>(chainBomb1::explode)
        ).scheduleFor(chainBomb1);

        if (chainBomb2.isActivated()) {
            System.out.println("ChainBomb activation test passed");
        } else {
            System.out.println("ChainBomb activation test failed");
        }
    }

    private Actor getActorByName(Scene scene, String name) {
        for (Actor actor : scene.getActors()) {
            if (actor.getName().equals(name)) {
                return actor;
            }
        }
        return null;
    }
}
