package fr.univlille;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

class DiceTest {
    @Test
    void testDiceClass() {
        Dice dice = new SimpleDice();
        for (int i = 0; i < 100; i++) {
            int value = dice.roll();
            assertTrue(value >= 1 && value <= 6, "Le dé doit être entre 1 et 6");
        }
    }

    @Test
    void testTwoDicesClass() {
        TwoDices twoDices = new TwoDices();
        for (int i = 0; i < 100; i++) {
            ArrayList<Integer> dices1 = twoDices.rollTwoDices();
            int result = dices1.get(0) + dices1.get(1);
            assertTrue(result >= 2 && result <= 12, "La somme de TwoDices doit être entre 2 et 12");
        }
    }
}
