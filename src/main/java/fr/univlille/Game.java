package fr.univlille;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class Game {
    private List<Player> players;
    private Board board;
    private GameDisplay display;
    private GameLogic logic;
    private boolean isRunning;
    
    public Game(List<Player> players) {
        this.players = players;
        this.board = new Board();
        this.display = new GameDisplay(board);
        this.logic = new GameLogic(board);
        this.isRunning = true;
    }

    public void displayBoard(List<Player> players) {
        display.displayBoard(players);
    }

    public void playTurn(List<Player> players) {
        logic.playTurn(players, display);
    
        // Vérifier si quelqu'un a gagné
        if (logic.hasWinner(players)) {
            Player winner = logic.getWinner(players);
            GameDisplay.showVictoryAnimation(winner);
            isRunning = false;
        }
        // Vérifier si le jeu doit se terminer (tous éliminés)
        else if (logic.shouldEndGame(players)) {
            GameDisplay.showMessage("Le jeu est terminé, il n'est pas autorisé aux perdants !", true);
            isRunning = false;
        }
    }

    private void cleanup() {
        display.cleanup();
    }

    public void start() {
        System.out.println("Début de la partie avec " + players + " !");

        // Affichage initial
        displayBoard(this.players);

        boolean quit = false;

        try {
            while (isRunning) {
                for (Player player : this.players) {
                    // Skip eliminated players
                    if (player.isEliminate()) {
                        GameDisplay.showMessage(player.getName() + " est éliminé et passe son tour.", true);
                        continue;
                    }
                    
                    player.isPlaying = true ;
                    while (player.isPlaying && !quit) {
                        GameDisplay.showKeybinds(new String[]{
                            "[Q] Quitter",
                            "[P] Conquérir une propriété",
                            "[C] Acheter des composants", 
                            "[⏎] Lancer les dés"
                        });
                        GameDisplay.showMessage("Tour de " + player.getName());;
                        display.clearInputBuffer(); // Vider le buffer avant de lire l'input (éviter spam input comme une main sur le clavier!!)
                        KeyStroke input = display.getTerminal().readInput();

                        if (input != null) {
                            if (input.getKeyType() == KeyType.Character) {
                                if (input.getCharacter() == 'q' || input.getCharacter() == 'Q') {
                                    player.isPlaying = false;
                                    quit = true;
                                    isRunning = false;
                                    GameDisplay.eraseKeybinds(4);
                                    break;
                                } else if (input.getCharacter() == 'p') {
                                    GameDisplay.eraseKeybinds(4);
                                    showPropertyPurchaseMenu(player, players);
                                } else if (input.getCharacter() == 'c') {
                                    // acheter composant pc sur propriétés joueur
                                    GameDisplay.eraseKeybinds(4);
                                    showComponentPurchaseMenu(player);
                                } else if (input.getCharacter() == 'r' || input.getCharacter() == 'R') {
                                    // Cheat code : forcer le redoublement du joueur
                                    CheatCode cheat = new CheatCode(player);
                                    cheat.forceRepeatYear();
                                    player.isPlaying = false; // terminer le tour après cheat
                                } else if (input.getCharacter() == 'e' || input.getCharacter() == 'E') {
                                    // Cheat code : éliminer le joueur
                                    CheatCode cheat = new CheatCode(player);
                                    cheat.eliminatePlayer();
                                    player.isPlaying = false; // terminer le tour après cheat
                                } else if (input.getCharacter() == 'f' || input.getCharacter() == 'F') {
                                    // Cheat code : toggle mode rapide
                                    GameDisplay.fastMode = !GameDisplay.fastMode;
                                    String mode = GameDisplay.fastMode ? "ACTIVÉ" : "DÉSACTIVÉ";
                                    GameDisplay.showMessage("Mode rapide " + mode, true);
                                } else if (input.getCharacter() >= '2' && input.getCharacter() <= '9') {
                                    // Cheat code : forcer le prochain lancer de dé pipé
                                    int cheatRoll = Character.getNumericValue(input.getCharacter());
                                    logic.setNextDiceRoll(cheatRoll);
                                    GameDisplay.showMessage("Cheat activé : prochain dé = " + cheatRoll, true);
                                    playTurn(players);
                                    displayBoard(players); // refresh après le tour
                                    player.isPlaying = false; // terminer le tour après cheat
                                }
                            } else if (input.getKeyType() == KeyType.Enter) {
                                playTurn(players);
                                displayBoard(players); // refresh après le tour
                                player.isPlaying = false;
                            }
                            GameDisplay.eraseKeybinds(4);     
                        }   
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de gérer l'affichage du jeu : Exception d'entrée/sortie");
        } finally {
            cleanup();
        }

        System.out.println("Partie terminée. Merci d'avoir joué !");
    }

    private void showPropertyPurchaseMenu(Player player, List<Player> players)  {

        ArrayList<PropertySquare> otherProperties = new ArrayList<>();

        for (Player p : players) {
            if (p.getID() != player.getID()) {
                for (PropertySquare property : p.getProperties()) {
                    otherProperties.add(property);
                }
            }
        }

        boolean propertySelection = true; 
        int selectedProperty = otherProperties.size() - 1; 

        int inputResult;

        while (propertySelection) {

            for (int i = 0; i < otherProperties.size(); i++) {
                String prefix = (i == selectedProperty) ? "> " : "  ";
                String suffix = (i == selectedProperty) ? " <" : "";
                GameDisplay.showMessageNoDelay(prefix + otherProperties.get(i).toStringForeigner() + suffix, 140, 55 - i);
            }

            GameDisplay.showKeybinds(new String[]{
                "[⏎] Sélectionner la propriété",
                "[↓] Déplacer vers le bas",
                "[↑] Déplacer vers le haut",
                "[Esc] Annuler"
            });

            GameDisplay.showMessageNoDelay("Sélectionnez une propriété");

            // Gérer la sélection de propriété

            inputResult = handleForeignPropertySelection(otherProperties, selectedProperty);

            if (inputResult == 1) {
                if (player.getInfluence() >= (int) (otherProperties.get(selectedProperty).getRoom().getPrice() * 0.01)) {
                    otherProperties.get(selectedProperty).getRoom().getOwner().removeProperty(otherProperties.get(selectedProperty));
                    otherProperties.get(selectedProperty).getRoom().setOwner(player);
                    player.addProperty(otherProperties.get(selectedProperty));

                    player.addInfluence(0 - (int) (otherProperties.get(selectedProperty).getRoom().getPrice() * 0.01));
                    GameDisplay.showMessage("Vous avez acheté : " + otherProperties.get(selectedProperty).getName(), true);
                    propertySelection = false;
                } else {
                    GameDisplay.showMessage("Vous n'êtes pas assez influent(e) pour acheter ceci.", true);
                }
            } else if (inputResult == -1) {
                propertySelection = false;
            } else if (inputResult == 2) {
                selectedProperty -= 1;
            } else if (inputResult == 3) {
                selectedProperty++;
            }
        }

        GameDisplay.eraseKeybinds(5 + otherProperties.size());
    }

    private int handleForeignPropertySelection(ArrayList<PropertySquare> properties, int currentProperty) {
        try {
            KeyStroke localInput = display.getTerminal().readInput();
            if (localInput != null) {
                if (localInput.getKeyType() == KeyType.ArrowDown && currentProperty > 0) {
                    return 2;
                } else if (localInput.getKeyType() == KeyType.ArrowUp && currentProperty < properties.size() - 1) {
                    return 3;
                } else if (localInput.getKeyType() == KeyType.Enter) {
                    return 1;
                } else if (localInput.getKeyType() == KeyType.Escape) {
                    GameDisplay.eraseKeybinds(4 + properties.size());
                    return -1;
                }
                GameDisplay.eraseKeybinds(4 + properties.size());
            }
        } catch (IOException e) {
            System.err.println("Erreur de saisie");
        }
        return 0;
    }

    // Méthode pour gérer le menu d'achat de composants
    private void showComponentPurchaseMenu(Player player) {
        if (player.getProperties().size() == 0) {
            GameDisplay.showMessage("Vous n'avez pas de propriété sur laquelle construire", true);
            return;
        }

        boolean propertySelection = true;
        int property = player.getProperties().size() - 1;
        int result;

        while (propertySelection) {
            // Afficher la liste des propriétés
            for (int i = 0; i < player.getProperties().size(); i++) {
                String prefix = (i == property) ? "> " : "  ";
                String suffix = (i == property) ? " <" : "";
                GameDisplay.showMessageNoDelay(prefix + player.getProperties().get(i).toStringMenu() + suffix, 140, 55 - i);
            }
            
            GameDisplay.showKeybinds(new String[]{
                "[⏎] Sélectionner la propriété",
                "[↓] Déplacer vers le bas",
                "[↑] Déplacer vers le haut",
                "[Esc] Annuler"
            });
            GameDisplay.showMessageNoDelay("Sélectionnez une propriété");

            result = handlePropertySelection(player, property);

            // Gérer la sélection de propriété
            if (result == 1) {
                PropertySquare selectedProperty = player.getProperties().get(property);
                if (!selectedProperty.getRoom().isPCComplete()) {
                    showPartPurchaseMenu(player, selectedProperty);
                } else {
                    GameDisplay.showMessage("Le PC de cette propriété est déjà complet.", true);
                }
            } else if (result == -1) {
                break;
            } else if (result == 2) {
                property -= 1;
            } else if (result == 3) {
                property++;
            }
            
            property = Math.max(0, Math.min(property, player.getProperties().size() - 1));
        }

        GameDisplay.eraseKeybinds(5 + player.getProperties().size());
    }

    // Méthode pour gérer la sélection d'une propriété
    private int handlePropertySelection(Player player, int currentProperty) {
        try {
            KeyStroke localInput = display.getTerminal().readInput();
            if (localInput != null) {
                if (localInput.getKeyType() == KeyType.ArrowDown && currentProperty > 0) {
                    return 2;
                } else if (localInput.getKeyType() == KeyType.ArrowUp && currentProperty < player.getProperties().size() - 1) {
                    return 3;
                } else if (localInput.getKeyType() == KeyType.Enter) {
                    return 1;
                } else if (localInput.getKeyType() == KeyType.Escape) {
                    GameDisplay.eraseKeybinds(4 + player.getProperties().size());
                    return -1;
                }
                GameDisplay.eraseKeybinds(4 + player.getProperties().size());
            }
        } catch (IOException e) {
            System.err.println("Erreur de saisie");
        }
        return 0;
    }

    // Méthode pour gérer le menu d'achat de pièces
    private void showPartPurchaseMenu(Player player, PropertySquare property) {
        boolean partSelection = true;
        int selectedPart = 0;
        
        while (partSelection) {
            // Afficher la liste des pièces
            for (int i = 0; i < Part.values().length; i++) {
                String partPrefix = property.getRoom().isPartBought(Part.values()[i]) ? "✓" : "✕";
                String prefix = (i == selectedPart) ? "> " : "  ";
                String suffix = (i == selectedPart) ? " <" : "";
                String partInfo = partPrefix + " " + Part.values()[i].getLabel() + ", " + Part.values()[i].getPrice() + "$";
                GameDisplay.showMessageNoDelay(prefix + partInfo + suffix, 140, 55 - i);
            }

            GameDisplay.showKeybinds(new String[]{
                "[⏎] Acheter la pièce",
                "[↓] Déplacer vers le bas",
                "[↑] Déplacer vers le haut",
                "[Esc] Annuler"
            });
            GameDisplay.showMessageNoDelay("Sélectionnez une pièce à acheter");

            // Gérer la sélection de pièce
            try {
                KeyStroke partInput = display.getTerminal().readInput();
                if (partInput != null) {
                    if (partInput.getKeyType() == KeyType.ArrowDown && selectedPart > 0) {
                        selectedPart -= 1;
                    } else if (partInput.getKeyType() == KeyType.ArrowUp && selectedPart < Part.values().length - 1) {
                        selectedPart++;
                    } else if (partInput.getKeyType() == KeyType.Enter) {
                        if (!property.getRoom().isPartBought(Part.values()[selectedPart])) {
                            property.getRoom().buyPart(Part.values()[selectedPart]);
                            partSelection = false;
                        } else {
                            GameDisplay.showMessage("Vous avez déjà acheté cette pièce.", true);
                        }
                    } else if (partInput.getKeyType() == KeyType.Escape) {
                        partSelection = false;
                    }
                    GameDisplay.eraseKeybinds(25);
                }
            } catch (IOException e) {
                System.err.println("Erreur de saisie");
            }
        }
    }

    // Méthode pour gérer le menu d'amélioration de propriété

}