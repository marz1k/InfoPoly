package fr.univlille;

public class OfficerSquare implements Square {
    private final String name;

    public OfficerSquare(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Case Prison: " + name;
    }
}
