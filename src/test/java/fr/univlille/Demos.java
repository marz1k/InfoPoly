package fr.univlille;

public class Demos {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("                    DEMONSTRATION COMPLETE DU JEU");
        System.out.println("=".repeat(80));
        
        System.out.println("\nChoisissez la demonstration a executer:");
        System.out.println("1. SQUARES - Demonstration des cases du board");
        System.out.println("2. CARDS - Demonstration du systeme de cartes");
        System.out.println("3. ALL - Toutes les demonstrations");
        
        if (args.length > 0) {
            switch (args[0].toLowerCase()) {
                case "squares":
                case "1":
                    SquareDemos.demonstrateSquares();
                    break;
                case "cards":
                case "2":
                    CardDemos.demonstrateCards();
                    break;
                case "all":
                case "3":
                default:
                    runAllDemonstrations();
                    break;
            }
        } else {
            runAllDemonstrations();
        }
    }
    
    private static void runAllDemonstrations() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                    EXECUTION DE TOUTES LES DEMOS");
        System.out.println("=".repeat(80));
        
        SquareDemos.demonstrateSquares();
        
        System.out.println("\n\n");
        
        CardDemos.demonstrateCards();
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                    FIN DES DEMONSTRATIONS");
        System.out.println("=".repeat(80));
    }
}