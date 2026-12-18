package assig3_2;

public class Gamer {
    private int goodFlipsCounter;
    private GamePlay game;

    public Gamer(GamePlay g){
        game = g;
        goodFlipsCounter = 0;
    }

    public synchronized void play(){

    }
    public synchronized int getScore(){return goodFlipsCounter;}
}
