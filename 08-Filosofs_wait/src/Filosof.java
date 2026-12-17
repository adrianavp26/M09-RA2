

public class Filosof extends Thread{
    private int numero;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;

    public Filosof(int numero){
        super("Fil" + numero);
        this.numero = numero;
        this.gana = 0;
    }

    // getters i setters

    public int getNumero() {
        return numero;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }
    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }
    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    private void esperar(int min, int max){
        try {
            Thread.sleep(min + (int) (Math.random() * (max -min)));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void agafarForquillaEsquerra(){
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            while(forquillaEsquerra.getPropietari() != Forquilla.LLIURE){
                System.out.println(getName() + " espera forquilla esq en mas de: " + forquillaEsquerra.getPropietari());
                try{
                    forquillaEsquerra.wait();
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            forquillaEsquerra.setPropietari(numero);
        }
    }

    public boolean agafarForquillaDreta(){
        synchronized (forquillaDreta) {
            if(forquillaDreta.getPropietari() == Forquilla.LLIURE){
                forquillaDreta.setPropietari(numero);
                return true;
            }
            return false;
        }
    }
    public void deixarForquilla(Forquilla f){
        synchronized (f) {
            f.setPropietari(Forquilla.LLIURE);
            f.notifyAll();
        }
    }

    public void agafarForquilles(){
        while (true) { 
            agafarForquillaEsquerra();
            if(agafarForquillaDreta()){
                System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero() + ") dreta(" + forquillaDreta.getNumero() + ") i gana: " + gana);
                return;
            }
            deixarForquilla(forquillaEsquerra);
            gana++;
            esperar(500, 1000);
        }
    }

    public void deixarForquilles(){
        deixarForquilla(forquillaDreta);
        deixarForquilla(forquillaEsquerra);
    }

    public void menjar(){
        agafarForquilles();
        System.out.println(getName() + " menja");
        esperar(1000, 2000);
        System.out.println(getName() + " ha acabat de menjar");
        deixarForquilles();
        gana = 0;
    }

    public void pensar(){
        System.out.println(getName() + " pensant");
        esperar(1000, 2000);
    }
    @Override
    public void run(){
        while (true) { 
            menjar();
            pensar();
        }
    }

}
