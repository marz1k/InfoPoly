package fr.univlille;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class TwoDicesTest {
    private TwoDices dices;

    @BeforeEach
    public void setUp() {
        dices = new TwoDices();
    }

    @Test
    public void testNormalRoll() {
        ArrayList<Integer> dices1 = dices.rollTwoDices();
        int result = dices1.get(0) + dices1.get(1);
        assertTrue(result >= 2 && result <= 12, "Le résultat doit être entre 2 et 12");
    }

    @Test
    public void testCheatCode() {
        dices.setNextRoll(7);
        ArrayList<Integer> dices1 = dices.rollTwoDices();
        int result = dices1.get(0) + dices1.get(1);
        assertEquals(7, result, "Le cheat code doit forcer le résultat à 7");
        
        // Le prochain lancer doit être normal
        ArrayList<Integer> dices2 = dices.rollTwoDices();
        int nextResult = dices2.get(0) + dices2.get(1);
        assertTrue(nextResult >= 2 && nextResult <= 12, "Après le cheat, retour au mode normal");
    }

    @Test
    public void testCheatCodeLimits() {
        dices.setNextRoll(15); // Valeur invalide
        ArrayList<Integer> dices1 = dices.rollTwoDices();
        int result = dices1.get(0) + dices1.get(1);
        assertTrue(result >= 2 && result <= 12, "Les valeurs invalides doivent être ignorées");
        assertTrue(result >= 2 && result <= 12, "Les valeurs < 2 doivent être ignorées");
    }

    @Test
    public void testMultipleRolls() {
        for (int i = 0; i < 100; i++) {
            ArrayList<Integer> dices1 = dices.rollTwoDices();
            int result = dices1.get(0) + dices1.get(1);
            assertTrue(result >= 2 && result <= 12, "Tous les lancers doivent être valides");
        }
    }
}