package fr.univlille;

public class ChanceCard {
    public final int id;
    public final int moneyValue;
    public final int influenceValue;
    public final String text;

    public ChanceCard(int id, int moneyValue, int influenceValue, String text) {
        this.id = id;
        this.moneyValue = moneyValue;
        this.influenceValue = influenceValue;
        this.text = text;
    }

    @Override
    public String toString() {
        return this.text;
    }

    public int getMoney() {
        return moneyValue;
    }

    public int getInfluence() {
        return influenceValue;
    }
}