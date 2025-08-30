import java.time.LocalDateTime;
import java.util.TreeSet;

class Reunion implements Comparable<Reunion> {
    LocalDateTime fecha;
    String asunto;

    public Reunion(LocalDateTime fecha, String asunto) {
        this.fecha = fecha;
        this.asunto = asunto;
    }

    @Override
    public int compareTo(Reunion otra) {
        return this.fecha.compareTo(otra.fecha);
    }

    @Override
    public String toString() {
        return fecha + " - " + asunto;
    }
}

public class AgendaReuniones {
    public static void main(String[] args) {
        TreeSet<Reunion> agenda = new TreeSet<>();
        agenda.add(new Reunion(LocalDateTime.now().plusDays(1), "Sprint Review"));
        agenda.add(new Reunion(LocalDateTime.now().plusHours(3), "Planificación"));
        agenda.add(new Reunion(LocalDateTime.now().plusDays(7), "Retrospectiva"));

        System.out.println("Primera reunión: " + agenda.first());
        System.out.println("Última reunión: " + agenda.last());
        System.out.println("Agenda completa: " + agenda);
    }
}

