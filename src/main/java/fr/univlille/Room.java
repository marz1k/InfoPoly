package fr.univlille;

import java.util.Map;
import java.util.HashMap;

public enum Room {
    AMPHI_1(1, "Amphi 1A04", 700, Group.BRONZE),
    AMPHI_2(2, "Amphi 1A06", 700, Group.BRONZE),
    TOILETTES(3, "Toilettes", 800, Group.BRONZE),
    SALLE_COM(5, "Salles de Comm", 1200, Group.SILVER),
    BIBLIOTHEQUE(6, "Bibliothèque IUT", 1200, Group.SILVER), 
    BUREAU_BEAUFILS(7, "Bureau M. Beaufils", 1500, Group.SILVER),
    SALLE_ADMIN(8, "Salle Admin", 1550, Group.SILVER),
    BUREAU_MICHELI(10, "Bureau M. Micheli", 1700, Group.GOLD),
    BUREAU_HAMMOUCHE(11, "Bureau Mme Hammouche", 1700, Group.GOLD),
    SALLE_BDE(12, "Local BDE", 1780, Group.GOLD),
    BUREAU_BASTE(14, "Bureau M. Baste", 2400, Group.PLATINUM),
    ÂNE(15, "Ânes", 2500, Group.PLATINUM),
    DISTRIBUTEUR(16, "Distributeur", 2600, Group.PLATINUM),
    CAFETARIA(17, "Cafetéria", 2900, Group.PLATINUM),
    PASSERELLE(19, "Passerelle", 3200, Group.DIAMOND),
    KIOSQUE(20, "Kiosque", 3200, Group.DIAMOND),
    PARKING(21, "Parking", 3600, Group.DIAMOND),
    VELO_ALMEIDA_COCO(22, "Vélo M. Almeida Coco", 3700, Group.DIAMOND),
    BUREAU_MATHIEU(24, "Bureau M. Mathieu", 4000, Group.SAPPHIRE),
    BUREAU_NONGAILLARD(25, "Bureau M. Nongaillard", 4000, Group.SAPPHIRE),
    BUREAU_DELECROIX(26, "Bureau M. Delecroix", 4200, Group.SAPPHIRE),
    RU(28, "RU", 4500, Group.RUBY),
    SALLE_ESCALADE_BASTE(29, "Salle Escalade M. Baste", 4600, Group.RUBY),
    BUREAU_GUYOMARCH(30, "Bureau M. Guyomarch", 4700, Group.RUBY),
    VELO_DELECROIX(32, "Vélo M. Delecroix", 5000, Group.EMERALD),
    METRO(33, "Métro Cité Scientifique", 5000, Group.EMERALD),
    VELO_BASTE(34, "Vélo M. Baste", 5200, Group.EMERALD),
    BUREAU_MAITRE_CLAVIER(35, "Bureau M. Clavier", 5500, Group.EMERALD);

    private final int position;
    private final String name;
    private final int price;
    private final Group group;
    private Player owner;
    private Map<Part, Boolean> PC;
    
    // Bonus d'influence pour PC complet (full composants)
    private static final int PC_COMPLETE_INFLUENCE_BONUS = 1;

    Room(int position, String name, int price, Group group) {
        this.position = position;
        this.name = name;
        this.price = price;
        this.group = group;
        this.owner = null;
        
        this.PC = new HashMap<Part, Boolean>();
        for (Part p : Part.values()) {
            this.PC.put(p, false);
        }
    }

    public String getName() {
        return this.name;
    }

    public void buyPart(Part p) {
        if (this.owner.getMoney() > p.getPrice()) {
            this.PC.put(p, true);
            GameDisplay.showMessage("Vous avez acheté " + p.getLabel() + " pour " + p.getPrice() + "$", true);
            this.owner.spendMoney(p.getPrice());
        } else {
            GameDisplay.showMessage("Vous n'avez pas assez d'argent pour acheter cette pièce.", true);
        }
    }

    public int getValidParts() {
        int count = 0;
        for (Boolean b : this.PC.values()) {
            if (b) {
                count++;
            }
        }
        return count;
    }

    public boolean isPartBought(Part p) {
        return this.PC.get(p);
    }

    public boolean isPCComplete() {
        for (Boolean b : this.PC.values()) {
            if (!b) {
                return false;
            }
        }
        return true;
    }

    public int getPrice() {
        int price = this.price;

        if (!isPCComplete()) {
            for (Part p : this.PC.keySet()) {
                if (this.PC.get(p)) {
                    price += p.getPrice() * 0.25;
                }
            }
        } else {
            price += 500;
        }

        return this.price;
    }

    public int getRent() {
        int price = (int) (this.price * 0.25);
        if (!this.isPCComplete()) {
            for (Part p : this.PC.keySet()) {
                if (this.PC.get(p)) {
                    price += p.getPrice() * 0.25;
                }
            }
        } else {
            price += 500;
        }
        return (int) (price);
    }

    public int getAdditionInfluence() {
        int influence = (int) (this.price * 0.002);
        for (Part p : this.PC.keySet()) {
            if (this.PC.get(p)) {
                influence += p.getPrice() * 0.002;
            }
        }
        // Bonus pour PC complet
        if (isPCComplete()) {
            influence += PC_COMPLETE_INFLUENCE_BONUS;
        }
        return influence;
    }

    public int getAdditionMoney() {
        int money = (int) (this.price * 0.05);
        for (Part p : this.PC.keySet()) {
            if (this.PC.get(p)) {
                money += p.getPrice() * 0.05;
            }
        }
        return money;
    }

    public Group getGroup() {
        return this.group;
    }

    public Player getOwner() {
        return this.owner;
    }
    
    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public boolean isOwned() {
        return this.owner != null;
    }

    public int getPosition() {
        return this.position;
    }



}
