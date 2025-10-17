package fr.univlille;
import java.util.ArrayList;

public class Board {
    
    private static ArrayList<Square> squares = new ArrayList<>();

    public Board() {
        BoardGeneration();
    }

    public static ArrayList<Square> getSquares() {
        return squares;
    }

    public int getPrisonSquarePosition() {
        int i = 0;
        for (Square square : Board.squares) {
            if (square.getClass() == PrisonSquare.class) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public void BoardGeneration(){
        for(int i = 0; i < 36; i++){
            if(i==0){
                Board.squares.add(new HallSquare("Hall"));
            }
            else if(i==4 || i==13 || i==23 || i==31){
                Board.squares.add(new LuckySquare("Chance"));
            }
            else if(i==9){
                Board.squares.add(new PrisonSquare("Salle DS"));
            }
            else if(i==27){
                Board.squares.add(new OfficerSquare("Allez en Salle DS"));
            }
            else if(i==18){
                Board.squares.add(new ParkSquare("Parc Gratuit"));
            }
            else{
                for(Room room : Room.values()){
                    if(room.getPosition() == i){
                        Board.squares.add(new PropertySquare(room));
                    }
                }
            }
            }
        
    }


    public Square getSquare(int index) {
        return Board.squares.get(index);
    }
}
