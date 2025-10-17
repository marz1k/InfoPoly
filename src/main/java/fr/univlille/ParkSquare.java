package fr.univlille;

public class ParkSquare implements Square {
    private final String name;

    public ParkSquare(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Case parc " + name;
    }
}
