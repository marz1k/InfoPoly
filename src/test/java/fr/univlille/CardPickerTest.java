package fr.univlille;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class CardPickerTest {
    @Test
    void testLoadAndPickChanceCards() {
        CardPicker picker = new CardPicker("chancecards1.csv");
        
        Set<Integer> ids = new HashSet<>();
        for (int i = 0; i < 10; i++) {
            ChanceCard card = picker.pickCard();
            assertNotNull(card);
            assertTrue(card.id > 0);
            assertNotNull(card.text);
            assertFalse(card.text.isEmpty());
            ids.add(card.id);
            System.out.println(card);
        }
        assertTrue(ids.size() > 1);
    }
}