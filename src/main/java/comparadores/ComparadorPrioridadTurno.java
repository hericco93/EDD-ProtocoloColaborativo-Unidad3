package comparadores;

import modelo.Turno;
import java.util.Comparator;

public class ComparadorPrioridadTurno implements Comparator<Turno> {
    @Override
    public int compare(Turno t1, Turno t2) {
        int comparacionPrioridad = Integer.compare(
                t1.getPrioridad().getNivel(),
                t2.getPrioridad().getNivel()
        );
        if (comparacionPrioridad != 0) {
            return comparacionPrioridad;
        }
        return Long.compare(t1.getOrdenLlegada(), t2.getOrdenLlegada());
    }
}