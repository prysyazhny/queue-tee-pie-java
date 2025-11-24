package org.example;

public class Puppy implements Cutie {

    @Override
    public String description() {
        return "A tiny puppy that wags its tail and makes adorable little barks.";
    }

    @Override
    public Integer cutenessRating() {
        return 10; 
    }

    @Override
    public String toString() {
        return "Puppy";
    }
}