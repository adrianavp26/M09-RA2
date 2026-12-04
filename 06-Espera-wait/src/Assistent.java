
public class Assistent extends Thread{
    
    private Esdeveniment esdeveniment;

    public Assistent(String nom, Esdeveniment esdeveniment){
        super(nom);
        this.esdeveniment = esdeveniment;
    }

    @Override 
    public void run(){
        while(true){
            if(Math.random() < 0.5){
                esdeveniment.ferReserva(this);
            }else{
                esdeveniment.cancelaReserva(this);
            }

            try {
                Thread.sleep((long) (Math.random() * 1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
