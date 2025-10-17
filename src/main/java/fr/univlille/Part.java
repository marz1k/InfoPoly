package fr.univlille;

public enum Part {
    GPU(500, "un GPU"),
    CPU(300, "un CPU"),
    RAM(100, "de la RAM"),
    STORAGE(200, "du stockage"),
    MOTHERBOARD(250, "une carte mère");

    private int price;
    private String label;

    Part(int price, String label) {
        this.price = price;
        this.label = label;
    }

    public int getPrice() {
        return this.price;
    }

    public String getLabel() {
        return this.label;
    }

}
