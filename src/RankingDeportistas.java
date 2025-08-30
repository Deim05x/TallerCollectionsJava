import java.util.*;

class Deportista {
    String apellido;
    int puntaje;
    public Deportista(String apellido, int puntaje) {
        this.apellido = apellido; this.puntaje = puntaje;
    }
    public String toString(){ return apellido+" ("+puntaje+")"; }
}

public class RankingDeportistas {
    public static void main(String[] args) {
        Comparator<Deportista> comp = Comparator
            .comparingInt((Deportista d)->-d.puntaje) // puntaje desc
            .thenComparing(d->d.apellido);           // apellido asc

        TreeSet<Deportista> ranking = new TreeSet<>(comp);
        ranking.add(new Deportista("Zapata",90));
        ranking.add(new Deportista("Alvarez",90));
        ranking.add(new Deportista("Gomez",80));

        ranking.stream().limit(10).forEach(System.out::println);
    }
}
