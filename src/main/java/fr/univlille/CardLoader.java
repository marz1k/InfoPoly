package fr.univlille ;

import java.io.*;
import java.util.*;

public class CardLoader {
    private final String csvResource;
    
    public CardLoader(String csvResource) {
        this.csvResource = csvResource;
    }
    
    public List<ChanceCard> loadCards() {
        List<ChanceCard> cards = new ArrayList<>();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(csvResource);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            reader.readLine(); // Skip header
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 4);
                if (parts.length >= 4) {
                    int id = Integer.parseInt(parts[0]);
                    int value_money = Integer.parseInt(parts[1]);
                    int value_influence = Integer.parseInt(parts[2]);
                    String text = parts[3].replace("\"", "");
                    cards.add(new ChanceCard(id, value_money, value_influence, text));
                }
            }
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Erreur chargement CSV: " + csvResource, e);
        }
        return cards;
    }
}