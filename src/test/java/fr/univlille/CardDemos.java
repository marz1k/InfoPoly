package fr.univlille;

import java.util.List;

public class CardDemos {
    
    public static void demonstrateCards() {
        System.out.println("=".repeat(80));
        System.out.println("                    DEMONSTRATION DU SYSTEME DE CARTES");
        System.out.println("=".repeat(80));
        
        try {
            displayCardSystem();
            displayAllCards();
            displayCardStatistics();
        } catch (Exception e) {
            System.out.println("Erreur lors du chargement des cartes: " + e.getMessage());
            System.out.println("Demonstration avec des cartes d'exemple:");
            displayExampleCards();
        }
    }
    
    private static void displayCardSystem() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              SYSTEME DE CARTES CHANCE");
        System.out.println("=".repeat(50));
        
        System.out.println("Les cartes Chance sont utilisees sur les cases LuckySquare");
        System.out.println("Positions des cases Chance: 4, 13, 23, 31");
        System.out.println("Chaque carte peut modifier:");
        System.out.println("  - L'argent du joueur (moneyValue)");
        System.out.println("  - L'influence du joueur (influenceValue)");
        System.out.println("  - Contient un texte descriptif");
    }
    
    private static void displayAllCards() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                TOUTES LES CARTES CHANCE");
        System.out.println("=".repeat(50));
        
        try {
            CardLoader loader = new CardLoader("chancecards1.csv");
            List<ChanceCard> cards = loader.loadCards();
            
            if (cards.isEmpty()) {
                System.out.println("Aucune carte trouvee dans le fichier CSV");
                return;
            }
            
            for (int i = 0; i < cards.size(); i++) {
                ChanceCard card = cards.get(i);
                System.out.printf("Carte %d:%n", i + 1);
                System.out.printf("  ID: %d%n", card.id);
                System.out.printf("  Argent: %+d%n", card.moneyValue);
                System.out.printf("  Influence: %+d%n", card.influenceValue);
                System.out.printf("  Texte: %s%n%n", card.text);
            }
        } catch (Exception e) {
            System.out.println("Impossible de charger les cartes: " + e.getMessage());
        }
    }
    
    private static void displayCardStatistics() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              STATISTIQUES DES CARTES");
        System.out.println("=".repeat(50));
        
        try {
            CardLoader loader = new CardLoader("chancecards1.csv");
            List<ChanceCard> cards = loader.loadCards();
            
            if (cards.isEmpty()) {
                System.out.println("Aucune statistique disponible");
                return;
            }
            
            int totalCards = cards.size();
            int positiveMoneyCards = 0;
            int negativeMoneyCards = 0;
            int positiveInfluenceCards = 0;
            int negativeInfluenceCards = 0;
            int totalMoney = 0;
            int totalInfluence = 0;
            
            for (ChanceCard card : cards) {
                totalMoney += card.moneyValue;
                totalInfluence += card.influenceValue;
                
                if (card.moneyValue > 0) positiveMoneyCards++;
                if (card.moneyValue < 0) negativeMoneyCards++;
                if (card.influenceValue > 0) positiveInfluenceCards++;
                if (card.influenceValue < 0) negativeInfluenceCards++;
            }
            
            System.out.println("Nombre total de cartes: " + totalCards);
            System.out.println("Cartes donnant de l'argent: " + positiveMoneyCards);
            System.out.println("Cartes retirant de l'argent: " + negativeMoneyCards);
            System.out.println("Cartes donnant de l'influence: " + positiveInfluenceCards);
            System.out.println("Cartes retirant de l'influence: " + negativeInfluenceCards);
            System.out.println("Impact moyen sur l'argent: " + (totalMoney / totalCards));
            System.out.println("Impact moyen sur l'influence: " + (totalInfluence / totalCards));
            
        } catch (Exception e) {
            System.out.println("Impossible de calculer les statistiques: " + e.getMessage());
        }
    }
    
    private static void displayExampleCards() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              CARTES D'EXEMPLE");
        System.out.println("=".repeat(50));
        
        ChanceCard[] exampleCards = {
            new ChanceCard(1, 200, 0, "Vous recevez une bourse d'etude!"),
            new ChanceCard(2, -100, 5, "Vous payez vos photocopies mais gagnez en reputation"),
            new ChanceCard(3, 0, -10, "Vous arrivez en retard en cours"),
            new ChanceCard(4, 150, 10, "Vous remportez un concours de programmation!")
        };
        
        for (int i = 0; i < exampleCards.length; i++) {
            ChanceCard card = exampleCards[i];
            System.out.printf("Carte exemple %d:%n", i + 1);
            System.out.printf("  Argent: %+d%n", card.moneyValue);
            System.out.printf("  Influence: %+d%n", card.influenceValue);
            System.out.printf("  Texte: %s%n%n", card.text);
        }
    }
}