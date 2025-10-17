package fr.univlille;

class testInfoPlayer {

    public static void main(String[] args) {

        Player player = new Player("Joueur 1");


        String[] info = {
                "=== INFOS JOUEUR ===",
                "",
                "Nom : " + player.getName(),
                "Argent : $" + player.getMoney(),
                "Position : " + player.getPosition(),
                //Affiche la progression du semestre
                player.showSemesterProgression(),
                "",

                player.isImprisoned() ? "Statut : EN PRISON (" + player.getTurnInPrison() + " tour(s))" : "",
                "",
                "ENTRÉE = Lancer les dés",
                "Q = Quitter la partie"

                

        };

        for (String line : info) {
            System.out.println(line);
        }


        
    }
    
}