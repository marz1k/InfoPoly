package fr.univlille;

import java.util.ArrayList;
import java.util.List;

public class GameLogic {
    private TwoDices dices;
    
    // Constantes du jeu
    private static final int BOARD_SIZE = 36;
    private static final int START_BONUS_MONEY = 1000;
    private static final int REPEAT_YEAR_POSITION = 1;
    private static final int ANIMATION_DELAY_MS = 100;
    private static final int INCOME_COLLECTION_DELAY_MS = 200;

    public GameLogic(Board board) {
        this.dices = new TwoDices();
    }

    public void playTurn(List<Player> players, GameDisplay display) {
        for (Player player : players) {
            if (player.isPlaying()) {
                // Si en prison, purger la sentence
                if (player.isImprisoned()) {
                    player.purgeSentence();
                    GameDisplay.showMessage("Vous êtes en PRISON pour encore " + player.getTurnInPrison() + " tour(s).", true);
                    return;
                }

                // Collecter les revenus des propriétés
                collectIncome(player);
                player.setRate();
                
                // Lancer les dés et bouger
                ArrayList<Integer> dices1 = dices.rollTwoDices();
                int diceRoll = dices1.get(0) + dices1.get(1);
                GameDisplay.diceAnimation(dices1.get(0), dices1.get(1));
                GameDisplay.showMessage("Dé : " + diceRoll, true);
                
                int oldPosition = player.getPosition();
                movePlayer(players, diceRoll, display);

                // Vérifier le bonus de passage par START
                if (!checkStartBonus(player, oldPosition, diceRoll)) {
                    return; // Arrêter le tour si le joueur est éliminé ou redouble
                }

                // Gérer la case actuelle
                Square currentSquare = getSquare(player.getPosition());
                if (currentSquare != null) {
                    player.applySquareEffects(currentSquare);
                }

                // Update l'afichage si changements après effets de la case
                display.displayBoard(players);

                // Récolter les revenus des propriétés se fait par la case départ

                // Vérifier redoublement sur case 1
                if (player.getPosition() == REPEAT_YEAR_POSITION) {
                    if (player.repeatYear()) {
                        GameDisplay.showMessage("Vous redoublez ! Vous devez repasser votre année.", true);
                    }
                }
            }
        }

    }

    public void collectIncome(Player player) {
        int initialMoney = player.getMoney();
        int initialInfluence = player.getInfluence();

        for (PropertySquare prop : player.getProperties()) {
            player.addMoney(prop.getRoom().getAdditionMoney());
            player.addInfluence(prop.getRoom().getAdditionInfluence());
        }

        // Afficher les gains
        if (player.getMoney() > initialMoney) {
            GameDisplay.showMessage("Vous avez gagné " + (player.getMoney() - initialMoney) + "$ grâce à vos propriétés !", true);
            GameDisplay.smartSleep(INCOME_COLLECTION_DELAY_MS);
        }
        if (player.getInfluence() > initialInfluence) {
            GameDisplay.showMessage("Vous avez gagné " + (player.getInfluence() - initialInfluence) + " d'influence grâce à vos propriétés !", true);
            GameDisplay.smartSleep(INCOME_COLLECTION_DELAY_MS);
        }
    }

    private void movePlayer(List<Player> players, int steps, GameDisplay display) {
        for (Player p : players) {
            if (p.isPlaying()) {
                for (int i = 0; i < steps; i++) {
                    p.move(1);
                    display.displayBoard(players);
                    GameDisplay.smartSleep(ANIMATION_DELAY_MS);
                }
            }
        }

    }

    private boolean checkStartBonus(Player player, int oldPosition, int diceRoll) {
        if (oldPosition + diceRoll >= BOARD_SIZE) {
            GameDisplay.showMessage("Vous avez passé la case DÉPART ! Recevez " + START_BONUS_MONEY + "$", true);
            player.addMoney(START_BONUS_MONEY);
            collectIncome(player);
            player.setInfluence(0);
            
            if (!player.attemptToPassRedoing()) {
                GameDisplay.showMessage("Vous avez échoué votre redoublement ! Vous êtes éliminé...", true);
                return false; // Arrêter le tour immédiatement
            } else if (player.isEliminate()) {
                GameDisplay.showMessage("Vous êtes éliminé...", true);
                return false; // Arrêter le tour immédiatement
            } else if (player.repeatYear()) {
                GameDisplay.showMessage("Vous redoublez ! Vous devez repasser votre année.", true);
                return false; // Arrêter le tour immédiatement
            } else {
                GameDisplay.showMessage("Félicitations ! Vous avez réussi votre semestre !", true);
                player.validSemester();
            }
        }
        return true; // Continuer le tour normalement
    }

    private Square getSquare(int position) {
        if (position < 0 || position >= Board.getSquares().size()) {
            return null;
        }
        return Board.getSquares().get(position);
    }


    public void setNextDiceRoll(int value) {
        dices.setNextRoll(value);
    }

    public boolean shouldEndGame(List<Player> players) {
        // Le jeu se termine seulement si tous les joueurs sont éliminés
        for (Player p : players) {
            if (!p.isEliminate()) {
                return false; // Au moins un joueur pas encore éliminé
            }
        }
        return true; // Tous les joueurs sont éliminés
    }

    public boolean hasWinner(List<Player> players) {
        int remainingPlayers = 0;
        for (Player p : players) {
            if (!p.isEliminate()) {
                remainingPlayers++;
            }
        }
        return remainingPlayers == 1;
    }

    public Player getWinner(List<Player> players) {
        for (Player p : players) {
            if (!p.isEliminate()) {
                return p;
            }
        }
        return null;
    }
}