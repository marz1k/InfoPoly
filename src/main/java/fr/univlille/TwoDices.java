package fr.univlille;

import java.util.ArrayList;

public class TwoDices {
    private SimpleDice firstDice = new SimpleDice();
    private SimpleDice secondDice = new SimpleDice();
    private int cheatValue = 0; // 0 = mode normal, sinon valeur forcée

    public ArrayList<Integer> rollTwoDices() {
        if (cheatValue > 0) {
            int result = cheatValue;
            cheatValue = 0; // Reset après utilisation
            int first, second;
            // Décomposition en deux dés valides (1-6)
            if (result <= 7) {
                first = Math.max(1, result - 1);
                second = result - first;
            } else {
                first = Math.min(6, result - 1);
                second = result - first;
                if (second > 6) {
                    second = 6;
                    first = result - second;
                }
            }
            // S'assure que les deux valeurs sont dans [1,6]
            first = Math.max(1, Math.min(6, first));
            second = Math.max(1, Math.min(6, second));
            ArrayList<Integer> cheatRoll = new ArrayList<>();
            cheatRoll.add(first);
            cheatRoll.add(second);
            return cheatRoll;
        }
        return new ArrayList<Integer>() {
            {
                add(firstDice.roll());
                add(secondDice.roll());
            }
        };
    }


    // Cheat code : forcer la prochaine valeur des dés
    public void setNextRoll(int value) {
        if (value >= 2 && value <= 12) {
            this.cheatValue = value;
        }
    }
}
