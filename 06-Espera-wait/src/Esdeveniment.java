
import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {

    private int placesMax;
    private int placesDisponibles;
    private List<Assistent> assistents;

    //constructor
    public Esdeveniment(int placesMax){

        this.placesMax = placesMax;
        this.placesDisponibles = placesMax;
        this.assistents = new ArrayList<>();

    }

    public synchronized void ferReserva(Assistent assistent){
        while(placesDisponibles == 0){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        //si que hi han places
        assistents.add(assistent);
        placesDisponibles--;
        System.out.println(assistent.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent){
        if(assistents.remove(assistent)){
            placesDisponibles++;
            System.out.println(assistent.getName() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        }else{
            System.out.println(assistent.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
        }
    }

}
