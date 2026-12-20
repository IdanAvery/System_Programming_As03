package assig3_2;
//Idan Abergel 208055665, Sveta Yashenko 323922328

public class Judge extends Thread{
    private final GamePlay gamePlay;

    public Judge(GamePlay gp){
        super("Judge");
        this.gamePlay = gp;
    }

    @Override public void run(){
        while (!Thread.currentThread().isInterrupted()){
            try{
                gamePlay.makeCoinAvail(false);
                Thread.sleep(1000);

                gamePlay.makeCoinAvail(true);
                Thread.sleep(500);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
