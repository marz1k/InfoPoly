package fr.univlille;

public class SimpleDice implements Dice {
    private java.util.Random random = new java.util.Random();
    
    @Override
    public int roll() {
        return random.nextInt(6) + 1; // 1 à 6
    }
}