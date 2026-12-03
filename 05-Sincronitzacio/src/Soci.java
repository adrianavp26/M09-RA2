import java.util.Random;

public class Soci extends Thread {
    private Compte compte = Compte.getInstance();

    private static final float aportacio = 10f;
    private static final int esperaMax = 100;
    private static final int maxAnys = 10;

    private Random random = new Random();
    
    //constructor
    public Soci(){
        
    }
    //getter
    public Compte getCompte() {
        return compte;
    }

    @Override 
    public void run(){
        for (int i= 0; i < maxAnys; i++ ) {
            for (int mes = 0; mes < 12; mes++) {
                synchronized (compte) {
                    if(mes % 2 == 0){
                    compte.setSaldo(compte.getSaldo() + aportacio);
                    }
                    else{
                        compte.setSaldo(compte.getSaldo() - aportacio);
                    }
                }
                
                try{
                    Thread.sleep(random.nextInt(esperaMax));
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
