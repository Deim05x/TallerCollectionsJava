import java.util.HashSet;

/**
 * Ejercicio 6 - Control de acceso por huella (HashSet)
 */
public class ControlAcceso {

    private HashSet<String> huellas = new HashSet<>();

    // Registrar una huella (ID único)
    public void registrarHuella(String id) {
        boolean agregado = huellas.add(id); // add() devuelve false si ya existía
        if (agregado) {
            System.out.println("Huella registrada: " + id);
        } else {
            System.out.println("⚠️ Huella duplicada, no se agregó: " + id);
        }
    }

    // Mostrar huellas registradas
    public void mostrarHuellas() {
        System.out.println("Huellas registradas: " + huellas);
        System.out.println("Total: " + huellas.size());
    }

    // Demo
    public static void main(String[] args) {
        ControlAcceso acceso = new ControlAcceso();

        acceso.registrarHuella("HUELLA-001");
        acceso.registrarHuella("HUELLA-002");
        acceso.registrarHuella("HUELLA-003");
        acceso.registrarHuella("HUELLA-001"); // duplicada
        acceso.registrarHuella("HUELLA-002"); // duplicada

        System.out.println("\n=== Estado final ===");
        acceso.mostrarHuellas();
    }
}
