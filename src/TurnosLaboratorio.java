
    import java.util.LinkedList;

/**
 * Ejercicio 2 - Turnos de laboratorio
 */
public class TurnosLaboratorio {
    private LinkedList<String> cola = new LinkedList<>();

    // Agregar turno normal (al final)
    public void agregarTurnoNormal(String estudiante) {
        cola.addLast(estudiante); // equivalente a offer()
        System.out.println("Turno normal agregado: " + estudiante);
    }

    // Agregar turno preferencial (al inicio)
    public void agregarTurnoPreferencial(String estudiante) {
        cola.addFirst(estudiante);
        System.out.println("Turno preferencial agregado: " + estudiante);
    }

    // Atender al siguiente (al frente de la cola)
    public String atenderSiguiente() {
        if (cola.isEmpty()) {
            System.out.println("No hay estudiantes en espera.");
            return null;
        }
        String atendido = cola.removeFirst();
        System.out.println("Atendiendo a: " + atendido);
        return atendido;
    }

    // Mostrar cola actual
    public void mostrarCola() {
        System.out.println("Cola actual: " + cola);
    }

    // Demo
    public static void main(String[] args) {
        TurnosLaboratorio lab = new TurnosLaboratorio();

        lab.agregarTurnoNormal("Ana");
        lab.agregarTurnoNormal("Pedro");
        lab.agregarTurnoNormal("Lucía");

        lab.mostrarCola();

        // Estudiante con equipo reservado (preferencial)
        lab.agregarTurnoPreferencial("Juan");

        lab.mostrarCola();

        // Atender en orden real
        lab.atenderSiguiente();
        lab.atenderSiguiente();

        lab.mostrarCola();
    }
}


