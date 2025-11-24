package org.example;

public class PygmyMarmoset implements Cutie {

    @Override
    public String description() {
        return "A tiny pygmy marmoset that clings to branches and squeaks.";
    }

    @Override
    public Integer cutenessRating() {
        return 8;
    }

    @Override
    public String toString() {
        return "Pygmy Marmoset";
    }
}