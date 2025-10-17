package fr.univlille;

import java.util.*;

public class CardPicker {
    private final List<ChanceCard> cards;
    private final Random random;
    
    public CardPicker(String csvResource) {
        CardLoader loader = new CardLoader(csvResource);
        this.cards = loader.loadCards();
        this.random = new Random();
    }
    
    public ChanceCard pickCard() {
        if (cards.isEmpty()) throw new IllegalStateException("Aucune carte disponible");
        return cards.get(random.nextInt(cards.size()));
    }
}
