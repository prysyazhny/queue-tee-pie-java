package org.example;

import java.util.ArrayList;
import java.util.List;

public class QueueTees {

    private final List<Cutie> items;
    private final int maxSize;

    public QueueTees() {
        this(3);
    }

    public QueueTees(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>(maxSize);
    }

    public void enqueue(Cutie cutie) {
        if (items.size() >= maxSize) {
            System.out.println("Queue is full! Cannot enqueue another cutie.");
            return;
        }
        items.add(cutie);
    }

    public Cutie dequeue() {
        if (items.isEmpty()) {
            System.out.println("Queue is empty! Nothing to dequeue.");
            return null;
        }
        return items.remove(0); 
    }

    public int size() {
        return items.size();
    }
}