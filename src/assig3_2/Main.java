package assig3_2;
//Idan Abergel 208055665, Sveta Yashenko 323922328

import javax.swing.*;

public class Main {
    public static void main(String[] args){
        GamePlay gamePlay = new GamePlay();

        Gamer player1 = new Gamer("Player 1", gamePlay);
        Gamer player2 = new Gamer("Player 2", gamePlay);
        Judge judge = new Judge(gamePlay);
        player1.start();
        player2.start();
        judge.start();

        try{
            player1.join();
            player2.join();
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        judge.interrupt();
        try {
            judge.join();
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        int score1 = player1.getScore();
        int score2 = player2.getScore();
        if (score1 > score2) System.out.println("pLayer 1 wins");
        else if (score2 > score1) System.out.println("player 2 wins");
        else System.out.println("tie");
    }
}
