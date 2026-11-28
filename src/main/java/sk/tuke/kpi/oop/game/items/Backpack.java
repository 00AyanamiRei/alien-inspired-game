package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.ActorContainer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Backpack extends AbstractActor implements ActorContainer<Collectible> {
    private String name;
    private int capacity;
    private List<Collectible> items;

    public Backpack(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public List<Collectible> getContent() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return items.size();
    }

    @Override
    public void add(Collectible item) {
        if (items.size() >= capacity) {
            throw new IllegalStateException(name + " is full");
        }
        items.add(item);
    }

    @Override
    public void remove(Collectible item) {
        items.remove(item);
    }

    @Override
    public Iterator<Collectible> iterator() {
        return items.iterator();
    }

    public Collectible peek() {
        if (items.isEmpty()) {
            return null;
        }
        return items.get(items.size() - 1);
    }

    public void shift() {
        if (!items.isEmpty()) {
            Collectible item = items.remove(items.size() - 1);
            items.add(0, item);
        }
    }
}
