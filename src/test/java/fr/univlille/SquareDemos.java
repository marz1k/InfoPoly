package fr.univlille;

public class SquareDemos {
    
    public static void demonstrateSquares() {
        System.out.println("=".repeat(80));
        System.out.println("                    DEMONSTRATION DES CASES DU BOARD");
        System.out.println("=".repeat(80));
        
        Board board = new Board();
        displayAllSquares(board);
        displayPropertiesByGroup();
        displaySpecialSquares(board);
        displayBoardStatistics(board);
    }
    
    private static void displayAllSquares(Board board) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         LISTE COMPLETE DES 36 CASES DU BOARD");
        System.out.println("=".repeat(50));
        
        for (int i = 0; i < 36; i++) {
            Square square = board.getSquare(i);
            String squareInfo = String.format("Position %2d: %s", i, getSquareDetails(square));
            System.out.println(squareInfo);
        }
    }
    
    private static void displayPropertiesByGroup() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              PROPRIETES PAR GROUPE");
        System.out.println("=".repeat(50));
        
        for (Group group : Group.values()) {
            System.out.println("\n--- " + group.name() + " ---");
            for (Room room : Room.values()) {
                if (room.getGroup() == group) {
                    System.out.printf("  Position %2d: %s - Prix: $%d%n", 
                        room.getPosition(), room.getName(), room.getPrice());
                }
            }
        }
    }
    
    private static void displaySpecialSquares(Board board) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                 CASES SPECIALES");
        System.out.println("=".repeat(50));
        
        for (int i = 0; i < 36; i++) {
            Square square = board.getSquare(i);
            if (!(square instanceof PropertySquare)) {
                String squareType = square.getClass().getSimpleName().replace("Square", "");
                System.out.printf("Position %2d: %s - Type: %s%n", 
                    i, square.getName(), squareType);
            }
        }
    }
    
    private static void displayBoardStatistics(Board board) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              STATISTIQUES DU BOARD");
        System.out.println("=".repeat(50));
        
        int propertyCount = 0;
        int specialCount = 0;
        int totalValue = 0;
        
        for (int i = 0; i < 36; i++) {
            Square square = board.getSquare(i);
            if (square instanceof PropertySquare) {
                propertyCount++;
                PropertySquare prop = (PropertySquare) square;
                totalValue += prop.getRoom().getPrice();
            } else {
                specialCount++;
            }
        }
        
        System.out.println("Nombre total de cases: 36");
        System.out.println("Proprietes: " + propertyCount);
        System.out.println("Cases speciales: " + specialCount);
        System.out.println("Valeur totale des proprietes: $" + totalValue);
        System.out.println("Prix moyen d'une propriete: $" + (totalValue / propertyCount));
        
        System.out.println("\nRepartition par groupe:");
        for (Group group : Group.values()) {
            long groupCount = 0;
            for (Room room : Room.values()) {
                if (room.getGroup() == group) {
                    groupCount++;
                }
            }
            if (groupCount > 0) {
                System.out.println("  " + group.name() + ": " + groupCount + " proprietes");
            }
        }
    }
    
    private static String getSquareDetails(Square square) {
        if (square instanceof PropertySquare) {
            PropertySquare prop = (PropertySquare) square;
            return prop.toString();
        } else if (square instanceof HallSquare) {
            return square.getName() + " (DEPART - Recevez $200)";
        } else if (square instanceof PrisonSquare) {
            return square.getName() + " (PRISON)";
        } else if (square instanceof OfficerSquare) {
            return square.getName() + " (ALLEZ EN PRISON)";
        } else if (square instanceof ParkSquare) {
            return square.getName() + " (CASE NEUTRE)";
        } else if (square instanceof LuckySquare) {
            return square.getName() + " (TIREZ UNE CARTE)";
        } else {
            return square.getName() + " (" + square.getClass().getSimpleName() + ")";
        }
    }
}