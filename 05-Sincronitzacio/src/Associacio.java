
public class Associacio {
    private static int numSocis = 1000;
    private Soci[] socis;

    public Associacio(){
        this.socis = new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempSocis(){
        for(Soci s : socis){
            s.start();
        }
    }
    public void esperaPeriodeSocis() throws InterruptedException{
        for(Soci s : socis){
            s.join();
        }
    }
    public void mostraBlancComptes(){
        System.out.printf("Saldo: %.2fn", socis[0].getCompte().getSaldo());
    }

    public static void main(String[] args) throws InterruptedException{
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBlancComptes();
    }
}
