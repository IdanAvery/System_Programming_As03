package assig3_2;

public class GamePlay {
    private boolean coin_available_;
    private int rounds_counter_;

    public GamePlay(){
        rounds_counter_ = 0;
    }

    public synchronized void makeCoinAvail(boolean val){
        coin_available_ = val;
        if (coin_available_){
            notifyAll();
        }
    }

    public synchronized int flipCoin(){

    }

    public synchronized int getNumOfRounds(){
        return rounds_counter_;
    }

}
