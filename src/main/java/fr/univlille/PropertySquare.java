package fr.univlille;

import java.io.IOException;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class PropertySquare implements Square {
    private boolean isBuyable = true ;
    private Room room;

    public PropertySquare(Room room) {
        this.room = room;
    }

    public String getName() {
        return room.getName();
    }

    public Room getRoom() {
        return room;
    }

    public int getPrice() {
        return this.room.getPrice() ;
    }

    public String getGroup() {
        return this.room.getGroup().toString() ;
    }

    public void buyLogic(Player buyer) {
        if (!this.isBuyable) {
            GameDisplay.showMessage("La propriété est déjà acquise ! Je suis sûr que " + this.getRoom().getOwner().getName() + " y est actuellement...", true);
            GameDisplay.showMessage("Appuyez sur [⏎] pour payer un loyer de " + this.room.getRent() + "$");
            while (true) {
                try {
                    GameDisplay.clearStaticInputBuffer(); // Vider le buffer
                    KeyStroke input = GameDisplay.staticTerminal.readInput();
                    if (input != null && input.getKeyType() == KeyType.Enter) {
                        break;
                    }
                } catch (IOException e) {
                    System.out.println(e);
                }
            }
            buyer.spendMoney(this.room.getRent());
            this.room.getOwner().addMoney(this.room.getRent());
            GameDisplay.showMessage(""); // Effacer le message de loyer
            GameDisplay.eraseKeybinds(2); // Effacer les keybinds "[Autre] Non" et "[Y] Oui"
            return;
        }
        
        try {
            GameDisplay.clearStaticInputBuffer(); // Vider le buffer
            KeyStroke input = GameDisplay.staticTerminal.readInput();
            if (input != null) {
                if (input.getKeyType() == KeyType.Character && (input.getCharacter() == 'y' || input.getCharacter() == 'Y')) {
                    GameDisplay.eraseKeybinds(2);
                    if (this.getPrice() > buyer.getMoney()) {
                        GameDisplay.showMessage("N'ayant pas assez d'argent, vous rentrez bredouille...", true);
                        return;
                    }
                    GameDisplay.showMessage("Vous avez acheté cette propriété pour : " + this.getPrice() + "$", true);
                    buyer.spendMoney(this.getPrice());
                    buyer.addProperty(this);
                    this.room.setOwner(buyer);
                    this.isBuyable = false;
                } 
            }
            
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public String toStringMenu() {
        String partlabel = "";
        if (this.room.isPCComplete()) {
            partlabel = "PC complet";
        } else {
            partlabel = this.room.getValidParts() + " composants";
        }
        
        return this.room.getName() + ", " + partlabel;
    }

    public String toStringForeigner() {
        return this.room.getName() + " (" + this.room.getOwner().getName() + ", " + (int) (this.room.getPrice() * 0.01) + " influence)";
    }

    @Override
    public String toString() {
        return room.getName() + " (Prix: " + room.getPrice() + "$ | Groupe: " + room.getGroup() + ")";
    }

}
