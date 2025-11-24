package org.example;

public class Kitty implements Cutie {

    @Override
    public String description() {
        return "A soft kitty that purrs and kneads blankets.";
    }

    @Override
    public Integer cutenessRating() {
        return 9;
    }

    @Override
    public String toString() {
        return "Kitty";
    }
}