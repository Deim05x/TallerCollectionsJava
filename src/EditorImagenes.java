import java.util.Stack;

/**
 * Ejercicio 3 - Deshacer edición de imágenes
 */
public class EditorImagenes {

    // Clase que representa una operación
    static class Operacion {
        String nombre;

        public Operacion(String nombre) {
            this.nombre = nombre;
        }

        @Override
        public String toString() {
            return nombre;
        }
    }

    // Pila de operaciones
    private Stack<Operacion> historial = new Stack<>();

    // Aplicar una operación (se guarda en el historial)
    public void aplicarOperacion(String nombre) {
        Operacion op = new Operacion(nombre);
        historial.push(op);
        System.out.println("Aplicada operación: " + op);
    }

    // Deshacer última operación
    public void deshacer() {
        if (historial.isEmpty()) {
            System.out.println("No hay operaciones para deshacer.");
            return;
        }
        Operacion op = historial.pop();
        System.out.println("Deshecha operación: " + op);
    }

    // Mostrar estado actual (historial restante)
    public void mostrarEstado() {
        System.out.println("Historial actual: " + historial);
    }

    // Demo
    public static void main(String[] args) {
        EditorImagenes editor = new EditorImagenes();

        // Secuencia de operaciones
        editor.aplicarOperacion("Recortar");
        editor.aplicarOperacion("Ajustar brillo");
        editor.aplicarOperacion("Rotar 90°");
        editor.aplicarOperacion("Agregar filtro sepia");
        editor.aplicarOperacion("Ajustar contraste");

        System.out.println("\n=== Estado antes de deshacer ===");
        editor.mostrarEstado();

        // Deshacer 3 veces
        editor.deshacer();
        editor.deshacer();
        editor.deshacer();

        System.out.println("\n=== Estado después de 3 undo ===");
        editor.mostrarEstado();
    }
}
