package assig3_2;
//Idan Abergel 208055665, Sveta Yashenko 323922328

public class Gamer extends Thread{
    private int goodFlipsCounter;
    private GamePlay gamePlay;
    private int latest_toss_result_;

    public Gamer(String name, GamePlay gp){
        super(name);
        this.gamePlay = gp;
        this.goodFlipsCounter = 0;
    }

    public synchronized void play(){
        while(!Thread.currentThread().isInterrupted() && gamePlay.getNumOfRounds() <= 10){
            latest_toss_result_ = gamePlay.flipCoin();
            if(latest_toss_result_ == 1) goodFlipsCounter++;

            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Override public void run(){play();}

    public synchronized int getScore(){return goodFlipsCounter;}
}
