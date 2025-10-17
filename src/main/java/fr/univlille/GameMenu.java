package fr.univlille;

import java.io.IOException;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import java.util.ArrayList;

public class GameMenu {

    private final String[] PlayerCreation_logo = new String[]{
        " ___              _   _               _                          ",
        "/ __|_ _ ___ __ _| |_(_)___ _ _    _ | |___ _  _ ___ _  _ _ _ ___",
        "| (__| '_/ -_) _` |  _| / _\\ '\\  | || / _\\ || / -_) || | '_(_-<",
        "\\___|_|\\___\\__,_|\\__|_\\___/_||_| \\__/\\___/\\_,_\\___|\\_,_|_| /__/",
        "                                                           "
    };

    private final String[] Infopoly_logo = new String[]{
      " /$$$$$$            /$$$$$$                              /$$          ",
      "|_  $$_/           /$$__  $$                            | $$          ",
      "  | $$   /$$$$$$$ | $$ \\__//$$$$$$   /$$$$$$   /$$$$$$ | $$ /$$   /$$",
      "  | $$  | $$__  $$| $$$$   /$$__  $$ /$$__  $$ /$$__  $$| $$| $$  | $$",
      "  | $$  | $$ \\ $$| $$_/  | $$ \\ $$| $$ \\ $$| $$ \\ $$| $$| $$  | $$",
      "  | $$  | $$  | $$| $$    | $$  | $$| $$  | $$| $$  | $$| $$| $$  | $$",
      "  /$$$$$$| $$  | $$| $$   |  $$$$$$/| $$$$$$$/|  $$$$$$/| $$|  $$$$$$$",
      "  |______/|__/  |__/|__/  \\______/ | $$____/\\______/  |__/\\____  $$",
      "                                    | $$                     /$$  | $$",
      "                                    | $$                    |  $$$$$$/",
      "                                    |__/                    \\______/ "
    };

    private GameDisplay gameMenu;
    private final String welcome = "\n\nBienvenue dans Infopoly.\n\n   [⏎] Lancer une partie\n   [Q] Quitter\n   [C] Crédits\n\n";

    private ArrayList<Player> players;
    private int playerCount;

    public GameMenu() {
        this.gameMenu = new GameDisplay(new Board());
    }

    public void showMainMenu() {

        // Capture input using lanterna
        try {
            while (true) {

                // Clear screen before showing logo and welcome message
                this.gameMenu.getTerminal().clearScreen();
                

                for (int i = 0 ; i < this.Infopoly_logo.length; i++) {
                    this.gameMenu.showMessageNoDelay(Infopoly_logo[i], 0, i + 20);
                }

                this.gameMenu.showMessage(welcome, 0, 40);

                KeyStroke input = this.gameMenu.getTerminal().readInput();
                if (input != null) {
                    if (input.getKeyType() == KeyType.Character && 
                        (input.getCharacter() == 'q' || input.getCharacter() == 'Q')) {
                        this.gameMenu.showMessage("Au revoir !", 0, 60);
                        System.exit(0);
                    } else if (input.getKeyType() == KeyType.Enter) {
                        this.players = new ArrayList<>();
                        this.createPlayers();
                    } else if (input.getKeyType() == KeyType.Character && 
                               (input.getCharacter() == 'c' || input.getCharacter() == 'C')) {
                        this.showCredits();
                        
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de gérer l'affichage du menu principal : Exception d'entrée/sortie");
        } finally {
            this.gameMenu.cleanup();
        }

    }

    public void createPlayers() {
        try {
            this.gameMenu.getTerminal().clearScreen();

            // Show player creation logo
            for (int i = 0 ; i < this.PlayerCreation_logo.length; i++) {
                this.gameMenu.showMessageNoDelay(this.PlayerCreation_logo[i], 0, i + 25);
            }

            this.gameMenu.showMessage("Combien de joueurs ? (2-6) : ", 0, 30);
            

            while (true) {
                KeyStroke input = this.gameMenu.getTerminal().readInput();
                if (input != null && input.getKeyType() == KeyType.Character) {
                    char ch = input.getCharacter();
                    if (ch >= '2' && ch <= '6') {
                        this.playerCount = ch - '0'; // Convert char to int
                        break;
                    }
                }
            }

            this.gameMenu.showMessageNoDelay(this.playerCount + " joueurs", 0, 30);

            for (int i = 0; i < this.playerCount; i++) {
                this.gameMenu.showMessage("Nom du joueur " + (i + 1) + " : ", 0, 32 + i);
                String playerName = "";
                while (true) {
                    KeyStroke nameInput = this.gameMenu.getTerminal().readInput();
                    if (nameInput != null) {
                        if (nameInput.getKeyType() == KeyType.Enter) {
                            if (playerName != "") {
                                break;
                            } // Finish input on Enter
                        } else if (nameInput.getKeyType() == KeyType.Backspace && !playerName.isEmpty()) {
                            playerName = playerName.substring(0, playerName.length() - 1);
                            this.gameMenu.showMessageNoDelay("Nom du joueur " + (i + 1) + " : " + playerName + " ", 0, 32 + i); // Clear last char
                        } else if (nameInput.getKeyType() == KeyType.Character) {
                            playerName += nameInput.getCharacter();
                            this.gameMenu.showMessageNoDelay("Nom du joueur " + (i + 1) + " : " + playerName, 0, 32 + i);
                        }
                    }
                }
                if (playerName.isEmpty()) {
                    playerName = "Joueur" + (i + 1);
                }
                this.players.add(new Player(playerName));



            }

            this.startGame();
        
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de gérer l'affichage du menu principal : Exception d'entrée/sortie");
            System.exit(-1);
        }
        
    }

    public void startGame() {
        Game game = new Game(this.players);
        game.start();
    }

    public void showCredits() {
        try {
            while (true) {



                // Clear screen before showing credits
                this.gameMenu.getTerminal().clearScreen();
                
                // Show "intectetor" logo (just for fun)
                for (int i = 0 ; i < this.Infopoly_logo.length; i++) {
                    this.gameMenu.showMessageNoDelay(this.Infopoly_logo[i], 0, i + 10);
                }

                this.gameMenu.showMessage("Crédits :\nJeu développé par l'équipe Infopoly.\n", 0, 25);
                this.gameMenu.showMessage("Baptiste Lavogiez", 0, 27);
                this.gameMenu.showMessage("Alex Marescaux", 0, 28);
                this.gameMenu.showMessage("Mark Zavadskyi", 0, 29);
                this.gameMenu.showMessage("El-Khair Nourdine", 0, 30);
                this.gameMenu.showMessage("Romain Harlaut", 0, 31);
                this.gameMenu.showMessage("Ethan Robert", 0, 32);
                this.gameMenu.showMessage("\nRéalisé en 2 jours et demi dans le cadre du projet agile 2025-2026.\n\n", 0, 33);
                this.gameMenu.showMessage("Appuyez sur [⏎] pour revenir au menu principal.\n", 0, 35);
            
                KeyStroke creditInput = this.gameMenu.getTerminal().readInput();
                if (creditInput != null && creditInput.getKeyType() == KeyType.Enter) {
                    this.showMainMenu(); // Retour au menu principal
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de gérer l'affichage des crédits : Exception d'entrée");
            System.exit(-1);
        }
    }

}




        
        

        