import java.time.LocalDateTime;
import java.util.PriorityQueue;

/**
 * Ejercicio 4 - Soporte técnico por severidad (PriorityQueue)
 */
public class MesaDeAyuda {

    // Enum para severidad
    enum Severidad {
        CRITICA(4), ALTA(3), MEDIA(2), BAJA(1);

        int nivel;
        Severidad(int nivel) { this.nivel = nivel; }
    }

    // Clase Ticket
    static class Ticket implements Comparable<Ticket> {
        String descripcion;
        Severidad severidad;
        LocalDateTime fechaCreacion;

        public Ticket(String descripcion, Severidad severidad, LocalDateTime fechaCreacion) {
            this.descripcion = descripcion;
            this.severidad = severidad;
            this.fechaCreacion = fechaCreacion;
        }

        @Override
        public int compareTo(Ticket otro) {
            // Primero comparar severidad (descendente)
            int cmp = Integer.compare(otro.severidad.nivel, this.severidad.nivel);
            if (cmp == 0) {
                // Si empatan, se atiende el más antiguo (fecha más antigua primero)
                cmp = this.fechaCreacion.compareTo(otro.fechaCreacion);
            }
            return cmp;
        }

        @Override
        public String toString() {
            return String.format("[%s] %s (creado: %s)", 
                    severidad, descripcion, fechaCreacion);
        }
    }

    // Cola de prioridad
    private PriorityQueue<Ticket> cola = new PriorityQueue<>();

    // Agregar ticket
    public void agregarTicket(String descripcion, Severidad severidad) {
        Ticket t = new Ticket(descripcion, severidad, LocalDateTime.now());
        cola.offer(t);
        System.out.println("Agregado: " + t);
    }

    // Atender ticket
    public void atenderTicket() {
        if (cola.isEmpty()) {
            System.out.println("No hay tickets pendientes.");
            return;
        }
        Ticket t = cola.poll();
        System.out.println("Atendiendo: " + t);
    }

    // Demo
    public static void main(String[] args) throws InterruptedException {
        MesaDeAyuda mesa = new MesaDeAyuda();

        mesa.agregarTicket("No funciona internet", Severidad.MEDIA);
        Thread.sleep(1000); // para diferenciar tiempos
        mesa.agregarTicket("Servidor caído", Severidad.CRITICA);
        Thread.sleep(1000);
        mesa.agregarTicket("Error en login", Severidad.ALTA);
        Thread.sleep(1000);
        mesa.agregarTicket("Cambio de clave", Severidad.BAJA);
        Thread.sleep(1000);
        mesa.agregarTicket("No carga aplicación", Severidad.ALTA);

        System.out.println("\n=== Atendiendo tickets en orden de prioridad ===");
        while (true) {
            if (mesa.cola.isEmpty()) break;
            mesa.atenderTicket();
        }
    }
}
