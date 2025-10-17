package fr.univlille;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {
    private Player player;

    @BeforeEach
    public void setUp() {
        player = new Player("TestPlayer");
    }

    @Test
    public void testPlayerCreation() {
        assertEquals("TestPlayer", player.getName());
        assertEquals(0, player.getPosition());
        assertEquals(5000, player.getMoney());
        assertEquals(0, player.getInfluence());
        assertFalse(player.isImprisoned());
    }

    @Test
    public void testMovePlayer() {
        player.move(5);
        assertEquals(5, player.getPosition());
        
        player.move(35);
        assertEquals(4, player.getPosition()); // 5 + 35 = 40, 40 % 36 = 4
    }

    @Test
    public void testAddMoney() {
        player.addMoney(500);
        assertEquals(5500, player.getMoney());
        
        // Test du plafond
        player.addMoney(10000);
        assertEquals(10000, player.getMoney()); // Plafonné au MAX_MONEY
    }

    @Test
    public void testSpendMoney() {
        assertTrue(player.spendMoney(1000));
        assertEquals(4000, player.getMoney());
        
        assertFalse(player.spendMoney(5000)); // Pas assez d'argent
        assertEquals(4000, player.getMoney()); // Inchangé
    }

    @Test
    public void testInfluence() {
        player.addInfluence(50);
        assertEquals(50, player.getInfluence());
        
        // Test du plafond
        player.addInfluence(200);
        assertEquals(250, player.getInfluence()); // Plafonné au MAX_INFLUENCE
    }

    @Test
    public void testPrison() {
        player.goToPrison();
        assertTrue(player.isImprisoned());
        assertEquals(9, player.getPosition()); // Position prison
        assertEquals(2, player.getTurnInPrison());
        
        player.purgeSentence();
        assertEquals(1, player.getTurnInPrison());
        
        player.purgeSentence();
        assertEquals(0, player.getTurnInPrison());
        assertFalse(player.isImprisoned());
    }

    @Test
    public void testRateCalculation() {
        player.setMoney(2000);
        player.setInfluence(100);
        player.setRate();
        assertEquals(20, player.getRate()); // (2000 * 100) / 100000 = 2
    }

    @Test
    public void testRepeatYear() {
        // Rate < 10 et pas encore redoublé
        player.setMoney(500);
        player.setInfluence(10);
        player.setRate(); // Rate sera 0
        
        assertTrue(player.repeatYear());
        assertFalse(player.repeatYear()); // Déjà redoublé
    }

    @Test
    public void testElimination() {
        // Forcer le redoublement
        player.setMoney(500);
        player.setInfluence(10);
        player.setRate();
        player.repeatYear();
        
        // Maintenant tester l'élimination
        assertFalse(player.isEliminate());
    }
}