package fr.univlille;

public class CheatCode {
    private Player player;

    CheatCode(Player player){
        this.player = player;
    }

    public void forceRepeatYear() {
        player.forceRepeatYear();
        GameDisplay.showMessage("Cheat activé : " + player.getName() + " va redoubler !", true);
    }

    public void eliminatePlayer() {
        player.forceElimination();
        GameDisplay.showMessage("Cheat activé : " + player.getName() + " est éliminé !", true);
    }
}
