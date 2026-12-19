package assig3_2;
//Idan Abergel 208055665, Sveta Yashenko 323922328
import java.util.concurrent.ThreadLocalRandom;

public class GamePlay {
    private boolean coin_available_;
    private int rounds_counter_;
    private int coin_flip_result_;

    public GamePlay(){
        coin_available_ = true;
        rounds_counter_ = 0;
    }

    public synchronized void makeCoinAvail(boolean val){
        coin_available_ = val;
        if (coin_available_){
            notifyAll();
        }
    }

    public synchronized int flipCoin(){
        while(!coin_available_){
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting for coin.");
                wait();
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return 0;
            }
        }
        System.out.println(Thread.currentThread().getName() + " is flipping coin");
        coin_available_ = false;
        rounds_counter_++;
        coin_flip_result_ = ThreadLocalRandom.current().nextInt(2);

        makeCoinAvail(true);
        return coin_flip_result_;
    }

    public synchronized int getNumOfRounds(){
        return rounds_counter_;
    }


}
