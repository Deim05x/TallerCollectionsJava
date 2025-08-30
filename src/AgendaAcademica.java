import java.time.LocalDate;
import java.util.*;

class Actividad {
    String nombre;
    public Actividad(String nombre) { this.nombre = nombre; }
    public String toString() { return nombre; }
}

public class AgendaAcademica {
    public static void main(String[] args) {
        TreeMap<LocalDate, List<Actividad>> agenda = new TreeMap<>();

        agenda.computeIfAbsent(LocalDate.now(), k -> new ArrayList<>()).add(new Actividad("Examen Java"));
        agenda.computeIfAbsent(LocalDate.now().plusDays(2), k -> new ArrayList<>()).add(new Actividad("Entrega Proyecto"));

        System.out.println("Más próxima: " + agenda.ceilingEntry(LocalDate.now()));

        System.out.println("Reporte semana:");
        System.out.println(agenda.subMap(LocalDate.now(), LocalDate.now().plusDays(7)));
    }
}
