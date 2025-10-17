package fr.univlille;

public class LuckySquare implements Square {
    private final String name;

    public LuckySquare(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Case Chance: " + name;
    }
}