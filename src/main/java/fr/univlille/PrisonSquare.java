package fr.univlille;

public class PrisonSquare implements Square {

    public final String name;

    public PrisonSquare (String name) {
        this.name = name;         
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Prison: " + name;
    }
}