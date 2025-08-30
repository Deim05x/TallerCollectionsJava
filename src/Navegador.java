import java.util.ArrayDeque;

/**
 * Ejercicio 5 - Navegación adelante/atrás
 */
public class Navegador {

    private ArrayDeque<String> pilaAtras = new ArrayDeque<>();
    private ArrayDeque<String> pilaAdelante = new ArrayDeque<>();
    private String paginaActual = "Inicio";

    // Visitar una nueva página
    public void visitar(String url) {
        if (paginaActual != null) {
            pilaAtras.push(paginaActual); // Guardar página actual en pila de atrás
        }
        paginaActual = url;
        pilaAdelante.clear(); // Al visitar nueva página, se borra la pila de adelante
        System.out.println("Visitando: " + paginaActual);
    }

    // Ir atrás
    public void atras() {
        if (pilaAtras.isEmpty()) {
            System.out.println("No hay páginas atrás.");
            return;
        }
        pilaAdelante.push(paginaActual); // Guardar actual en pila de adelante
        paginaActual = pilaAtras.pop();  // Recuperar última de atrás
        System.out.println("Retrocediendo a: " + paginaActual);
    }

    // Ir adelante
    public void adelante() {
        if (pilaAdelante.isEmpty()) {
            System.out.println("No hay páginas adelante.");
            return;
        }
        pilaAtras.push(paginaActual);   // Guardar actual en pila de atrás
        paginaActual = pilaAdelante.pop(); // Recuperar de pila de adelante
        System.out.println("Avanzando a: " + paginaActual);
    }

    // Mostrar estado actual
    public void mostrarEstado() {
        System.out.println("Página actual: " + paginaActual);
        System.out.println("Historial atrás: " + pilaAtras);
        System.out.println("Historial adelante: " + pilaAdelante);
    }

    // Demo
    public static void main(String[] args) {
        Navegador nav = new Navegador();

        nav.mostrarEstado();
        nav.visitar("google.com");
        nav.visitar("youtube.com");
        nav.visitar("openai.com");

        nav.atras();
        nav.atras();

        nav.adelante();

        nav.visitar("stackoverflow.com");

        System.out.println("\n=== Estado final ===");
        nav.mostrarEstado();
    }
}
