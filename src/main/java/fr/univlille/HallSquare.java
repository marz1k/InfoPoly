package fr.univlille;

public class HallSquare implements Square {
    private final String name;

    public HallSquare(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Case de départ " + name;
    }

    
    
}
