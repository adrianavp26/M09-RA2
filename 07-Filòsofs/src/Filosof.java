public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;

    public Filosof(String nom){
        super(nom);
        this.gana = 0;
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

    public int getGana(){ return gana;}

    private void esperar(int min, int max){
        try {
            Thread.sleep(min + (int) (Math.random() * (max - min)));

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar(){
        boolean haMenjat = false;

        while(!haMenjat){
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");

                    esperar(1000, 2000);

                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    gana = 0;
                    haMenjat = true;
                } else {
                    // Derecha ocupada, dejamos a la izquierda para no bloquear
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    esperar(500, 1000);
                }
            }else {
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                esperar(500, 1000);

            }
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        esperar(1000, 2000);     // piensa entre 1 y 2 s
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }

}
