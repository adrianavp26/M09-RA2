public class Taula {

    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs){
        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];
        
        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }
        
    }
}
