package fr.univlille;

import java.util.ArrayList;
import java.util.List;

class Player {
    private String name;
    private int position;
    private int money;
    private int turnInPrison;
    private int influence;
    private int rate;
    private boolean hasRepeatedYear;
    private boolean hasCompletedRedoingYear = false;
    private int semestre;
    private List<PropertySquare> properties;
    private int influenceThreshold; // Seuil d'influence requis pour réussir

    // En train de jouer ?
    public boolean isPlaying ;
    
    // Constantes du jeu
    private static final int MAX_MONEY = 10000;
    private static final int MAX_INFLUENCE = 1000;
    private static final int STARTING_MONEY = 5000;
    private static final int STARTING_INFLUENCE_THRESHOLD = 30;
    private static final int PRISON_TURNS = 2;
    private static final int PRISON_POSITION = 9;
    private static final int MINIMUM_PASS_RATE = 10;
    private final int ID;

    private static int ID_count = 0;
    
    public Player(String name) {
        this.name = name;
        this.position = 0;
        this.money = STARTING_MONEY;
        this.influence = 0;
        this.rate = 0;
        this.turnInPrison = 0;
        this.hasRepeatedYear = false;
        this.semestre = 1;
        this.properties = new ArrayList<>();

        this.ID = ID_count;
        ID_count++;


        this.isPlaying = false ;
        this.influenceThreshold = STARTING_INFLUENCE_THRESHOLD;
    }
    
    // Getters simples
    public String getName() { return name; }
    public int getPosition() { return position; }
    public int getMoney() { return money; }
    public int getInfluence() { return influence; }
    public int getRate() { return rate; }
    public int getTurnInPrison() { return turnInPrison; }
    public int getSemestre() { return semestre; }
    public boolean isPlaying() { return isPlaying; }
    public boolean hasRepeatedYear() { return hasRepeatedYear; }
    public List<PropertySquare> getProperties() { return properties; }
    
    // Setters simples
    public void setPosition(int position) { this.position = position % 36; }
    public void setMoney(int money) { this.money = money; }
    public void setInfluence(int influence) { 
        this.influence = Math.min(influence, MAX_INFLUENCE); 
    }
    
    public void setRate(int rate) { 
        this.rate = rate; 
    }

    public int getID() {
        return this.ID;
    }
    

    // Méthodes d'action
    public void move(int steps) {
        if (!isImprisoned()) {
            position = (position + steps) % 36;
        }
    }
    
    public void addMoney(int amount) {
        money = Math.min(money + amount, MAX_MONEY);
    }
    
    public boolean spendMoney(int amount) {
        if (money >= amount) {
            money -= amount;
            return true;
        }
        return false;
    }
    
    public void addInfluence(int amount) {
        influence = Math.min(influence + amount, MAX_INFLUENCE);
    }
    
    public void addProperty(PropertySquare property) {
        properties.add(property);
    }

    public void removeProperty(PropertySquare property) {
        properties.remove(property);
    }
    
    // Vérifier si le joueur a assez d'influence pour une dépense
    public boolean canAffordInfluence(int cost) {
        return influence >= cost;
    }
    
    // Méthodes de prison
    public boolean isImprisoned() { 
        return turnInPrison > 0;
    }
    
    public void goToPrison() {
        turnInPrison = PRISON_TURNS;
        position = PRISON_POSITION;
    }
    
    public void purgeSentence() {
        if (turnInPrison > 0) {
            turnInPrison--;
        }
    }
    
    // Calcul du taux de réussite
    public void setRate() {
        rate = calculateInfluenceRate();
    }
    
    private int calculateInfluenceRate() {
        return Math.min(getInfluence() * 20 / this.influenceThreshold, 20);
    }

    //Passage d'un semestre
    public void validSemester(){
        this.semestre ++;
        this.influenceThreshold = (int)(this.influenceThreshold * 2.5);
        this.influence = 0;
    }
    
    // Gestion du redoublement - un joueur ne peut redoubler qu'une seule fois
    public boolean repeatYear() {
        if (rate < MINIMUM_PASS_RATE && !hasRepeatedYear) {
            hasRepeatedYear = true;
            return true;
        }
        return false;
    }
    
    public boolean isEliminate() {
        return hasRepeatedYear && hasCompletedRedoingYear && rate < MINIMUM_PASS_RATE;
    }
    
    // Méthode pour tenter de valider son redoublement
    public boolean attemptToPassRedoing() {
        if (hasRepeatedYear && !hasCompletedRedoingYear) {
            hasCompletedRedoingYear = true;
            return rate >= MINIMUM_PASS_RATE;
        }
        return true; // Pas en redoublement, donc pas d'échec possible
    }
    
    // Méthodes pour les cheat codes
    public void forceRepeatYear() {
        this.hasRepeatedYear = true;
    }
    
    public void forceElimination() {
        this.hasRepeatedYear = true;
        this.hasCompletedRedoingYear = true;
        this.rate = 5; // Inférieur au minimum de 10
    }
    
    // Affichage de la progression du semestre
    public String showSemesterProgression() {
        StringBuilder progression = new StringBuilder();
        progression.append("Semestre ").append(semestre).append(" : ");
        
        int filledBars = Math.min(rate, 20);
        for (int i = 0; i < filledBars; i++) {
            progression.append("|");
        }
        for (int i = filledBars; i < 20; i++) {
            progression.append(".");
        }
        return progression.toString();
    }
    
    // Gestion des effets des cases
    public void applySquareEffects(Square square) {
        GameDisplay.showMessage("Vous êtes tombé sur : " + square.toString(), true);
        
        if (square instanceof PropertySquare) {
            GameDisplay.showKeybinds(new String[]{
                "[Autre] Non",
                "[Y]     Oui"
            });
            GameDisplay.showMessage("Souhaitez-vous l'acquérir ? Prix : " + ((PropertySquare) square).getPrice() + "$");
            ((PropertySquare) square).buyLogic(this);
        } else if (square instanceof LuckySquare) {
            GameDisplay.showMessage("Vous avez gagné une carte !", true);
            ChanceCard card = new CardPicker("chancecards1.csv").pickCard();
            
            GameDisplay.drawChanceCard((card));
            int moneyChange = card.getMoney();
            int influenceChange = card.getInfluence();

            this.setMoney(this.getMoney() + moneyChange);
            this.setInfluence(this.getInfluence() + influenceChange);

            if (moneyChange != 0) {
                GameDisplay.showMessage("Votre argent a changé de " + (moneyChange) + "$", true);
            }
            if (influenceChange != 0) {
                GameDisplay.showMessage("Votre influence a changé de " + (influenceChange), true);
            }
        } else if (square instanceof OfficerSquare) {
            GameDisplay.showMessage("Allez en PRISON !", true);
            this.goToPrison();
        } else if (square instanceof PrisonSquare) {
            if (this.isImprisoned()) {
                GameDisplay.showMessage("Vous êtes encore en PRISON pour " + this.getTurnInPrison() + " tour(s) supplémentaire(s).", true);
            } else {
                GameDisplay.showMessage("Vous pouvez voir les prisonniers...", true);
            }
            this.purgeSentence();
        }
    }
}