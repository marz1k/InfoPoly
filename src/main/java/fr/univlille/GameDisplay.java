package fr.univlille;

import java.io.IOException;
import java.util.List;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor.ANSI;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

public class GameDisplay {
    private Terminal terminal;
    private Board board;
    public static Terminal staticTerminal;
    
    // Mode rapide pour accélérer le jeu
    public static boolean fastMode = false;
    
    // Méthode centralisée pour les délais
    public static void smartSleep(int milliseconds) {
        if (!fastMode && milliseconds > 0) {
            try {
                Thread.sleep(milliseconds);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Constantes de position pour l'affichage
    private static final int DICE_ANIMATION_X = 150;
    private static final int DICE_ANIMATION_Y = 40;
    private static final int PROPERTIES_INFO_X_START = 160;
    private static final int PROPERTIES_INFO_Y_START = 20;
    private static final int MESSAGE_DEFAULT_X = 140;
    private static final int MESSAGE_DEFAULT_Y = 62;

    // ASCII art as a String array
    private static final String[] ascii_art = {
        "                                                                       .@..@@            ",
        "                                                                     .@.@@@@.@.          ",
        "                                                                   .@..@@@@@@@.@.        ",
        "                                                                 .@@.@@@@@@@@@@@.@.      ",
        "                                                                @@.@@@@.@@@@@@@@@..@.    ",
        "                                                              @@.@@@@@..@@@@@@@@@@@.@@.  ",
        "                                                            .@.@@@@@@@..@@@@@@@@@@@@@.@@.",
        "                                                   @..    .@.@@@.@@@@@@@@@@@@@@@@@@@@.@@.",
        "                                               @.....@  .@.@@@@@@.....@..@@@@@@@@@@.@@.  ",
        "                                           @........@ .@@.@@@@@@@@@@@@@@.@.@@@@@@..@.    ",
        "                                           ........@@@@.@@@..@@@@@@@@@@@@@.@.@@@.@.      ",
        "                                          ........@@...@@@@@@..@@@@@@@@@@@@@@@.@.        ",
        "                                         ........@@.....@@@@@@.@.@@@@@@@.@@@.@.          ",
        "                                        @....@@@@.............@@.@.@@@..@@.@@            ",
        "                                       @.@@.@@.......@@@@@@@@..@@@.@..@@.@@.             ",
        "                                           ...@....@@@@@@@@@@@..@@@@.@.@@.                ",
        "                                         .@@....@@@@@@@@@@@@@@..@@@@..@.                  ",
        "                                       .@@.@@@@@..@.@@@@@@@@@@..@@@.@.                    ",
        "                                      @@.@@@....@@.@.@@@@@@@@..@@.@.                      ",
        "                                    .@.@@@..@@@.@.@@.@.......@@.@.                        ",
        "                                  .@.@@@..@@@@@@..@@@@@@@@@@@.@@                          ",
        "                                .@.@@@@@@@..@@@@..@@@@@@@@@.@@.                           ",
        "                              .@.@@@@@@@@@@....@.@@@@@@@@.@@.                             ",
        "                            .@@.@@......@..@@.@.@@@@@@@@.@.                               ",
        "                          .@@.@@.@.@@@@@@@..@@@.@.@@@@.@.                                 ",
        "                         @@.@@@..@@@@@@@@@@..@@@@.@@.@.                                   ",
        "                       .@.@@@@@..@@@@@@@@@@@@@@@@@.@.                                     ",
        "                     .@.@@@.@@@..@@@@@@@@@@..@@@.@@                                       ",
        "                   .@.@@@..@@@@@@.@@@@@@@@.@@@.@@.                                        ",
        "                 .@.@@@.@.@@@@@@@.@..@@..@.@.@@.                                          ",
        "               .@@.@@@@@.@.@@@@.@@@@...@@@@.@.                                            ",
        "             .@@.@@@.@.@@@.@..@.@@@@@@@@@.@.                                              ",
        "            @@.@@@@@@@.@.@@@..@@@@@@@@@.@.                                                ",
        "          .@.@@@@@@@@@@@.@.@@@..@@@@@.@@                                                  ",
        "        .@.@@@@@@@@@@@@@@@..@@@@.@@.@@                                                    ",
        "      .@.@@@@@........@@@.....@@@.@@.                                                     ",
        "    .@..@@..@@@@..@@@@@@@@@@@@@.@@.                                                       ",
        "  .@@.@@@@@.@.@@@@..@@@@@@@@@@.@.                                                         ",
        ".@@.@@@@@@@@@.@.@@@.@.@@@@@@.@.                                                           ",
        ".@@.@@@@@@@@@@@.@.@@@.@.@@.@.                                                             ",
        "  .@@.@@@@@@@@@@@.@.@@@@.@@                                                               ",
        "    .@..@@@@@@@@@@@.@@.@@                                                                 ",
        "      .@.@@@@@@@@@@@.@@.                                                                 ",
        "        .@.@@@@@@@..@.                                                                    ",
        "          .@.@@@@.@.                                                                     ",
        "            @@..@.                                                                        "
    };

    // ASCII art for the little card (chance card)
    private static final String[] chancecard_ascii_art = {
        "                  @@          ",
        "                @@@@@@        ",
        "               @@@@@@@@@      ",
        "             @@@@@@@@@@@@@    ",
        "           @@@@@@@@@@@@@@@@@  ",
        "         @@@.@@@@@.@...@@@..@@",
        "       @@@@@.@@@........@@@@@ ",
        "     @@@@..@@@@.@.......@@@   ",
        "   @@@@@@@@...........@@@     ",
        " @@@@@.@@@.......@....@       ",
        "@@@@@@@@@@..........@         ",
        "  @@@@@@@@.......@@           ",
        "    @@@@@@@...@@@             ",
        "      @@@@@@@@@@              ",
        "        @@@@@@                ",
        "          @@                  "
    };



    public GameDisplay(Board board) {
        this.board = board;
        try {
            this.terminal = new DefaultTerminalFactory().createTerminal();
            this.terminal.enterPrivateMode();
            GameDisplay.staticTerminal = this.terminal;
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de charger l'affichage du jeu");
            Thread.currentThread().interrupt();
        }
    }

    public Terminal getTerminal() {
        return terminal;
    }

    // Méthode pour vider le buffer d'entrées et éviter l'accumulation de touches
    public void clearInputBuffer() {
        try {
            while (terminal.pollInput() != null) {
                // Vider le buffer en lisant toutes les entrées en attente
            }
        } catch (IOException e) {
            // Ignorer les erreurs de clearing du buffer
        }
    }

    // Version statique pour compatibilité avec PropertySquare
    public static void clearStaticInputBuffer() {
        if (staticTerminal != null) {
            try {
                while (staticTerminal.pollInput() != null) {
                    // Vider le buffer en lisant toutes les entrées en attente
                }
            } catch (IOException e) {
                // Ignorer les erreurs de clearing du buffer
            }
        }
    }

    public void displayBoard(List<Player> players) {
        try {
            terminal.clearScreen();
            terminal.setCursorPosition(new TerminalPosition(0, 0));
            terminal.flush();
        } catch (IOException e) {
            System.err.println("Erreur d'affichage");
            return;
        }

        drawBoardFrame();
        drawSquares();
        drawPlayers(players);
        drawPropertiesInfo(players);
    }

    private void drawBoardFrame() {
        // Cadre supérieur
        System.out.print(" ");
        for (int i = 0; i < 9; i++) {
            System.out.print("_____________");
        }
        System.out.println("____ ");

        // Lignes du haut
        for (int i = 0; i < 6; i++) {
            System.out.print("|              ");
            for (int j = 0; j < 8; j++) {
                System.out.print("|            ");
            }
            System.out.println("|              |");
        }

        System.out.print("|______________");
        for (int i = 0; i < 8; i++) {
            System.out.print("|____________");
        }
        System.out.println("|______________|");

        // Lignes du milieu (8 rangées)
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("|              |");
                for (int k = 0; k < 103; k++) {
                    System.out.print(" ");
                }
                System.out.println("|              |");
            }
            if (i != 7) {
                System.out.print("|______________|");
                for (int k = 0; k < 103; k++) {
                    System.out.print(" ");
                }
                System.out.println("|______________|");
            }
        }

        // Cadre inférieur
        System.out.print("|");
        for (int i = 0; i < 9; i++) {
            System.out.print("_____________");
        }
        System.out.println("_____|");

        for (int i = 0; i < 6; i++) {
            System.out.print("|              ");
            for (int j = 0; j < 8; j++) {
                System.out.print("|            ");
            }
            System.out.println("|              |");
        }

        System.out.print("|______________");
        for (int i = 0; i < 8; i++) {
            System.out.print("|____________");
        }
        System.out.println("|______________|");

        // Dessiner l'art ASCII du plateau
        drawAsciiArt();

    }

    // Méthode pour dessiner l'art ASCII du plateau et des cartes
    private void drawAsciiArt() {
        try {
            // Art ASCII principal du plateau
            for (int i = 0; i < ascii_art.length; i++) {
                terminal.setCursorPosition(new TerminalPosition(24, 9 + i));
                terminal.setForegroundColor(ANSI.RED);
                terminal.putString(ascii_art[i]);
                terminal.setForegroundColor(ANSI.DEFAULT);
            }
    
            // Art ASCII des cartes chance
            for (int i = 0 ; i < chancecard_ascii_art.length; i++) {
                terminal.setCursorPosition(new TerminalPosition(85, 38 + i));
                terminal.setForegroundColor(ANSI.YELLOW);
                terminal.putString(chancecard_ascii_art[i]);
                terminal.setForegroundColor(ANSI.DEFAULT);
            }
            
            terminal.flush();
        } catch (IOException e) {
            System.err.println("Erreur lors du dessin de l'art ASCII");
        }
    }

    private void drawSquares() {
        try {
            int[] corner = { 15, 5 }, horiz = { 13, 7 }, vert = { 14, 6 };

            // Coin supérieur gauche (case 18)
            drawSquare(board.getSquare(18), corner, 1, 1);

            // Rangée du haut (cases 19-26)
            for (int i = 19; i < 27; i++) {
                int x = 1 + corner[0] + horiz[0] * (i - 19);
                drawSquare(board.getSquare(i), horiz, x, 1);
            }

            // Coin supérieur droit (case 27)
            drawSquare(board.getSquare(27), corner, 1 + corner[0] + horiz[0] * 8, 1);

            // Côté droit (cases 28-35)
            for (int i = 28; i < 36; i++) {
                int x = 1 + corner[0] + horiz[0] * 8;
                int y = 1 + corner[1] + vert[1] * (i - 28);
                drawSquare(board.getSquare(i), vert, x, y);
            }

            // Coin inférieur droit (case 0)
            int x = 1 + corner[0] + horiz[0] * 8;
            int y = 1 + corner[1] + vert[1] * 8;
            drawSquare(board.getSquare(0), corner, x, y);

            // Rangée du bas (cases 1-8)
            for (int i = 1; i < 9; i++) {
                int posX = 1 + corner[0] + horiz[0] * (8 - i);
                int posY = 1 + corner[1] + vert[1] * 8;
                drawSquare(board.getSquare(i), horiz, posX, posY);
            }

            // Coin inférieur gauche (case 9)
            drawSquare(board.getSquare(9), corner, 1, 1 + corner[1] + vert[1] * 8);

            // Côté gauche (cases 10-17)
            for (int i = 17; i >= 10; i--) {
                int posY = 1 + corner[1] + vert[1] * (17 - i);
                drawSquare(board.getSquare(i), vert, 1, posY);
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du dessin des cases");
        }
    }

    private void drawSquare(Square square, int[] size, int x, int y) throws IOException {
        ANSI color = ANSI.DEFAULT;

        if (square instanceof LuckySquare) {
            color = ANSI.RED;
        } else if (square instanceof PropertySquare) {
            PropertySquare prop = (PropertySquare) square;
            color = prop.getRoom().getGroup().getColor();
        }

        String name = "";
        if (square instanceof PropertySquare) {
            PropertySquare prop = (PropertySquare) square;
            name += " (" + prop.getPrice() + "$) ";
        }
        name += square.getName();
        String text = fitText(name, size[0]);
        String[] lines = text.split("\n");

        terminal.setForegroundColor(color);
        for (int i = 0; i < lines.length; i++) {
            int centerX = x + (size[0] / 2) - (lines[i].length() / 2);
            int centerY = y + (size[1] / 2) - (lines.length / 2) + i;
            terminal.setCursorPosition(new TerminalPosition(centerX, centerY));
            terminal.putString(lines[i]);
        }
        terminal.setForegroundColor(ANSI.DEFAULT);
    }

    private static String fitText(String text, int maxWidth) {
        if (text.length() <= maxWidth)
            return text;

        StringBuilder result = new StringBuilder();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();

        for (String word : words) {
            if (line.length() + word.length() + 1 <= maxWidth) {
                if (line.length() > 0)
                    line.append(" ");
                line.append(word);
            } else {
                if (line.length() > 0) {
                    result.append(line).append("\n");
                    line = new StringBuilder(word);
                } else {
                    result.append(word.substring(0, maxWidth)).append("\n");
                }
            }
        }
        if (line.length() > 0)
            result.append(line);
        return result.toString();
    }

    private void drawPlayers(List<Player> players) {
        ANSI[] colors = { ANSI.RED, ANSI.GREEN, ANSI.YELLOW, ANSI.BLUE, ANSI.CYAN, ANSI.MAGENTA };
        int i = 0;
        for (Player player : players) {
            try {
                int[] coords = getPlayerPosition(player.getPosition());
                if (coords != null) {
                    terminal.setForegroundColor(colors[i % colors.length]);
                    drawCross(coords[0], coords[1]);
                    terminal.setForegroundColor(ANSI.DEFAULT);
                }
                i++;
            } catch (IOException e) {
                System.err.println("Erreur d'affichage du joueur");
            }
        }
    }

    private void drawCross(int centerX, int centerY) throws IOException {
        // Centre de la croix
        terminal.setCursorPosition(new TerminalPosition(centerX, centerY));
        terminal.putString("●");

        // Bras horizontal (gauche et droite)
        terminal.setCursorPosition(new TerminalPosition(centerX - 1, centerY));
        terminal.putString("●");
        terminal.setCursorPosition(new TerminalPosition(centerX + 1, centerY));
        terminal.putString("●");

        // Bras vertical (haut et bas)
        terminal.setCursorPosition(new TerminalPosition(centerX, centerY - 1));
        terminal.putString("●");
        terminal.setCursorPosition(new TerminalPosition(centerX, centerY + 1));
        terminal.putString("●");
    }

    private int[] getPlayerPosition(int position) {
        int[] corner = { 15, 5 }, horiz = { 13, 7 }, vert = { 14, 6 };

        if (position >= 19 && position <= 26) {
            // Rangée du haut - bas de case
            return new int[] { 1 + corner[0] + horiz[0] * (position - 19) + horiz[0] / 2, 1 + corner[1] + 0 };
        } else if (position >= 28 && position <= 35) {
            // Côté droit - bas de case
            return new int[] { 1 + corner[0] + horiz[0] * 8 + corner[0] / 2,
                    1 + corner[1] + vert[1] * (position - 28) + vert[1] + 0 };
        } else if (position >= 1 && position <= 8) {
            // Rangée du bas - attention : plus haute position Y, donc bas de plateau
            return new int[] { 1 + corner[0] + horiz[0] * (8 - position) + horiz[0] / 2,
                    1 + corner[1] + vert[1] * 8 + corner[1] + 1 };
        } else if (position >= 10 && position <= 17) {
            // Côté gauche - bas de case
            return new int[] { 1 + corner[0] / 2,
                    1 + corner[1] + vert[1] * (17 - position) + vert[1] -1 };
        } else {
            // Cases spéciales (coins) - bas de case
            if (position == 0)
                return new int[] { 1 + corner[0] + horiz[0] * 8 + corner[0] / 2,
                        1 + corner[1] + vert[1] * 8 + corner[1] + 1 };
            if (position == 9)
                return new int[] { 1 + corner[0] / 2,
                        1 + corner[1] + vert[1] * 8 + corner[1] + 1 };
            if (position == 18)
                return new int[] { 1 + corner[0] / 2, 1 + corner[1] + 1 };
            if (position == 27)
                return new int[] { 1 + corner[0] + horiz[0] * 8 + corner[0] / 2, 1 + corner[1] + 1 };
        }
        return null;
    }

    // Retourne la prédiction basée sur la note actuelle du joueur (ça lui indique bien)
    private String getPredictionText(Player player) {
        if (player.getRate() < 10) {
            if (player.hasRepeatedYear()) {
                // Vérifier si le joueur a déjà tenté son redoublement
                if (player.isEliminate()) {
                    return " - ÉLIMINÉ";
                } else {
                    return " - Risque l'élimination";
                }
            } else {
                return " - Va redoubler";
            }
        } else {
            return " - Passe l'année !";
        }
    }

    // Propriétés (homonyme) avec les infos des joueurs et leurs possessions géniales
    private void drawPropertiesInfo(List<Player> players) {
        try {
            int xStep = 60, yStep = 8;
            ANSI[] colors = { ANSI.RED, ANSI.GREEN, ANSI.YELLOW, ANSI.BLUE, ANSI.CYAN, ANSI.MAGENTA };

            for (int i = 0; i < players.size(); i++) {
                Player player = players.get(i);

                int col = i % 3;
                int row = i / 3;
                int x = PROPERTIES_INFO_X_START + col * xStep;
                int y = PROPERTIES_INFO_Y_START + row * yStep;
                int currentY = y;

                // Choisir une couleur différente pour chaque joueur
                ANSI color = colors[i % colors.length];
                terminal.setForegroundColor(color);

                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString("=== " + player.getName() + " ===");

                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString(player.showSemesterProgression());

                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString("Argent : " + player.getMoney() + "$");
                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString("Influence : " + player.getInfluence());
                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString(player.getRate() + "/20" + getPredictionText(player));

                if (player.isImprisoned()) {
                    terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                    terminal.putString("EN PRISON (" + player.getTurnInPrison() + " tours)");
                }

                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString("Propriétés :");

                List<PropertySquare> properties = player.getProperties();
                if (properties.isEmpty()) {
                    terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                    terminal.putString("Aucune propriété");
                } else {
                    for (PropertySquare prop : properties) {
                        String propInfo = "- " + prop.toString() ;
                        terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                        terminal.putString(propInfo);
                    }
                }
                // Ligne vide après chaque joueur (dans son cadrant)
                terminal.setCursorPosition(new TerminalPosition(x, currentY++));
                terminal.putString("");

                // Remettre la couleur par défaut
                terminal.setForegroundColor(ANSI.DEFAULT);
            }
            terminal.flush();

        } catch (IOException e) {
            System.err.println("Erreur d'affichage des propriétés");
        }
    }

    // Méthode appelée à un tirage de chancecard
    public static void drawChanceCard(ChanceCard card) {
        if (card == null)
            return;

        try {
            // Position centrale pour afficher la carte
            int cardX = 180;
            int cardY = 40;

            // Afficher le cadre de la carte avec l'art ASCII existant
            staticTerminal.setForegroundColor(ANSI.YELLOW);
            for (int i = 0; i < chancecard_ascii_art.length; i++) {
                staticTerminal.setCursorPosition(new TerminalPosition(cardX, cardY + i));
                staticTerminal.putString(chancecard_ascii_art[i]);
            }

            // Afficher le texte de la carte au centre
            String cardText = "CHANCE";
            staticTerminal.setCursorPosition(new TerminalPosition(cardX + 10, cardY + 8));
            staticTerminal.putString(cardText);

            // Afficher la description de la carte en dessous
            String description = fitText(card.toString(), 25);
            String[] lines = description.split("\n");

            staticTerminal.setForegroundColor(ANSI.WHITE);
            for (int i = 0; i < lines.length; i++) {
                int textX = cardX + 15 - (lines[i].length() / 2);
                staticTerminal.setCursorPosition(new TerminalPosition(textX, cardY + chancecard_ascii_art.length + 2 + i));
                staticTerminal.putString(lines[i]);
            }

            staticTerminal.setForegroundColor(ANSI.DEFAULT);
            staticTerminal.flush();
            
            // Délai pour permettre au joueur de bien voir la carte
            smartSleep(4000);
        } catch (IOException e) {
            System.err.println("Erreur lors de l'affichage de la carte chance");
        }
    }

    // Méthode pour animer l'apparition d'une carte chance
    private void drawChanceAnimation() {
        try {
            int cardX = 180;
            int cardY = 40;

            // Animation simple : faire clignoter la zone
            for (int blink = 0; blink < 3; blink++) {
                // Effacer la zone
                for (int i = 0; i < chancecard_ascii_art.length + 5; i++) {
                    terminal.setCursorPosition(new TerminalPosition(cardX, cardY + i));
                    for (int j = 0; j < 30; j++) {
                        terminal.putCharacter(' ');
                    }
                }
                terminal.flush();

                // Afficher l'art ASCII
                terminal.setForegroundColor(ANSI.YELLOW);
                for (int i = 0; i < chancecard_ascii_art.length; i++) {
                    terminal.setCursorPosition(new TerminalPosition(cardX, cardY + i));
                    terminal.putString(chancecard_ascii_art[i]);
                }
                terminal.setForegroundColor(ANSI.DEFAULT);
                terminal.flush();
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Méthode publique pour afficher une carte chance avec animation complète
    public void showChanceCard(ChanceCard card) {
        drawChanceAnimation();
        drawChanceCard(card);

        // Afficher un message d'instruction
        showMessage("Appuyez sur ENTRÉE pour continuer...", 180, 52);
    }

    // Affiche des options d'input
    public static void showKeybinds(String[] keybinds) {
        for (int i = 0 ; i < keybinds.length ; i++) {
            try {
                staticTerminal.setForegroundColor(ANSI.WHITE_BRIGHT);
                showMessageNoDelay(keybinds[i], 140, 60 - i, false);
                staticTerminal.setForegroundColor(ANSI.DEFAULT);
            } catch (IOException e) {
                System.err.println("Erreur d'affichage des raccourcis");
                System.exit(-1);
            }
        }
    }

    // Enleve les options d'input
    public static void eraseKeybinds(int n) {
        for (int i = 0 ; i < n ; i++) {
            try {
                staticTerminal.setCursorPosition(new TerminalPosition(140, 60 - i));
                for (int j = 0 ; j < 30 ; j++) {
                    staticTerminal.putCharacter(' ');
                }
                staticTerminal.flush();
            } catch (IOException e) {
                System.err.println("Erreur d'effacement des raccourcis");
                System.exit(-1);
            }
        }
    }

    // Méthode utilitaire pour formater les messages longs
    private static String formatLongMessage(String message) {
        if (message.length() > 60 && message.indexOf('\n') == -1) {
            // Find first space character after 60th character
            // Cut the line here to avoid breaking words
            int splitIndex = message.indexOf(' ', 60);
            if (splitIndex == -1)
                splitIndex = 60; // If no space found, split at 60
            message = message.substring(0, splitIndex) + "\n" + message.substring(splitIndex + 1);
        }
        return message;
    }

    public static void showMessage(String message) {
        message = formatLongMessage(message);
        showMessage(message, MESSAGE_DEFAULT_X, MESSAGE_DEFAULT_Y, false);
    }

    public static void showMessage(String message, boolean calculateReadingTime) {
        showMessage(message, MESSAGE_DEFAULT_X, MESSAGE_DEFAULT_Y, calculateReadingTime);
    }

    public static void showMessage(String message, int x, int y) {
        showMessage(message, x, y, false);
    }

    public static void showMessage(String message, int x, int y, boolean calculateReadingTime) {
        if (staticTerminal == null)
            return;

        // Calculate reading time based on message length
        int readingTime = 0;
        if (calculateReadingTime) {
            readingTime = Math.max(1500, message.length() * 50);
        }

        try {
            String[] lines = message.split("\n");
            for (int i = 0; i < lines.length; i++) {
                staticTerminal.setCursorPosition(new TerminalPosition(x, y + i));
                // Effacer complètement la ligne (largeur de 100 caractères)
                for (int j = 0; j < 100; j++) {
                    staticTerminal.putCharacter(' ');
                }
                staticTerminal.setCursorPosition(new TerminalPosition(x, y + i));
                // Afficher le message caractère par caractère
                for (char c : lines[i].toCharArray()) {
                    staticTerminal.putCharacter(c);
                    staticTerminal.flush();
                    smartSleep(8);
                }
            }
            smartSleep(readingTime); // Pause pour lire
        } catch (IOException e) {
            System.err.println("Erreur d'affichage du message");
        }
    }

    public static void showMessageNoDelay(String message) {
        message = formatLongMessage(message);
        showMessageNoDelay(message, MESSAGE_DEFAULT_X, MESSAGE_DEFAULT_Y, false);
    }

    public static void showMessageNoDelay(String message, boolean calculateReadingTime) {
        showMessageNoDelay(message, MESSAGE_DEFAULT_X, MESSAGE_DEFAULT_Y, calculateReadingTime);
    }

    public static void showMessageNoDelay(String message, int x, int y) {
        showMessageNoDelay(message, x, y, false);
    }

    public static void showMessageNoDelay(String message, int x, int y, boolean calculateReadingTime) {
        if (staticTerminal == null)
            return;

        int readingTime = 0;
        if (calculateReadingTime) {
            readingTime = Math.max(2000, message.length() * 50);
        }

        try {
            String[] lines = message.split("\n");
            for (int i = 0; i < lines.length; i++) {
                staticTerminal.setCursorPosition(new TerminalPosition(x, y + i));
                // Effacer complètement la ligne (largeur de 100 caractères)
                for (int j = 0; j < 100; j++) {
                    staticTerminal.putCharacter(' ');
                }
                staticTerminal.setCursorPosition(new TerminalPosition(x, y + i));
                // Afficher le message
                staticTerminal.putString(lines[i]);
                staticTerminal.flush();
            }
            smartSleep(readingTime); // Pause pour lire
        } catch (IOException e) {
            System.err.println("Erreur d'affichage du message");
        }
    }
    
    // Motifs des dés (de 1 à 6)
    private static final String[] DICE_PATTERNS = {
        "+-------+\n|       |\n|   o   |\n|       |\n+-------+", // 1
        "+-------+\n| o     |\n|       |\n|     o |\n+-------+", // 2
        "+-------+\n| o     |\n|   o   |\n|     o |\n+-------+", // 3
        "+-------+\n| o   o |\n|       |\n| o   o |\n+-------+", // 4
        "+-------+\n| o   o |\n|   o   |\n| o   o |\n+-------+", // 5
        "+-------+\n| o   o |\n| o   o |\n| o   o |\n+-------+"  // 6
    };

    public static void diceAnimation(int dice1, int dice2) {
        // Animation de lancer avec 3 cycles d'animation
        for(int cycle = 0; cycle < 3; cycle++) {
            for(int pattern = 0; pattern < DICE_PATTERNS.length; pattern++) {
                smartSleep(60);
                // Afficher deux dés côte à côte pendant l'animation
                String twoRandomDice = DICE_PATTERNS[pattern] + "\n" + 
                                      DICE_PATTERNS[DICE_PATTERNS.length - pattern - 1];
                showMessageNoDelay(twoRandomDice, DICE_ANIMATION_X, DICE_ANIMATION_Y);
            }
        }
        
        // Afficher le résultat final
        String finalDice = DICE_PATTERNS[dice1-1] + "\n" + DICE_PATTERNS[dice2-1];
        showMessageNoDelay(finalDice, DICE_ANIMATION_X, DICE_ANIMATION_Y);
    }

    public static void showVictoryAnimation(Player winner) {
        String[] victoryMessages = {
            "VICTOIRE ! ",
            "" + winner.getName() + " GAGNE ! ",
            "FÉLICITATIONS ! "
        };
        
        // Animation avec 5 cycles de clignotement
        for(int cycle = 0; cycle < 5; cycle++) {
            smartSleep(300);
            for(String msg : victoryMessages) {
                showMessageNoDelay(msg, MESSAGE_DEFAULT_X - 10, MESSAGE_DEFAULT_Y + cycle * 2);
            }
            smartSleep(300);
            // Effacer les messages
            for(int i = 0; i < victoryMessages.length; i++) {
                showMessageNoDelay("", MESSAGE_DEFAULT_X - 10, MESSAGE_DEFAULT_Y + cycle * 2 + i);
            }
        }
        
        // Affichage final
        showMessage(winner.getName() + " remporte la partie ! ", true);
        showMessage("Néanmoins ce n'est que le début et plusieurs professeurs sont déjà à vos trousses...", true);
        showMessage("Fort d'une grande agilité (très grande), vous évitez leurs tacles... À suivre", true);
    }

    public void cleanup() {
        try {
            if (terminal != null) {
                terminal.exitPrivateMode();
                terminal.close();
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la fermeture");
            try {
                terminal.close(); 
            } catch (IOException f) {
                System.err.println("Erreur lors de la fermeture");
                System.exit(-1);
            }    
        }
        }
    }
