import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Ejercicio 1 - Catálogo de libros
 */
public class CatalogoLibros {

    // Clase modelo
    static class Libro {
        String titulo;
        String autor;
        int anio;
        String isbn;

        public Libro(String titulo, String autor, int anio, String isbn) {
            this.titulo = titulo;
            this.autor = autor;
            this.anio = anio;
            this.isbn = isbn;
        }

        @Override
        public String toString() {
            return String.format("%s (%d) — %s [ISBN:%s]", titulo, anio, autor, isbn);
        }
    }

    // Lista interna donde se almacenan los libros
    private final List<Libro> libros = new ArrayList<>();

    // Agregar libro
    public void agregar(Libro libro) {
        libros.add(libro);
    }

    // Eliminar por ISBN (si existe)
    public boolean eliminarPorISBN(String isbn) {
        return libros.removeIf(l -> l.isbn.equals(isbn));
    }

    // Buscar por autor (case-insensitive)
    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : libros) {
            if (l.autor.equalsIgnoreCase(autor)) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // Listar por año ascendente (no modifica la lista original)
    public List<Libro> listarPorAnioAsc() {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(Comparator.comparingInt(l -> l.anio)); // Comparator por año ascendente
        return copia;
    }

    // Obtener los N más recientes (por defecto 5)
    public List<Libro> cincoMasRecientes() {
        return topNMasRecientes(5);
    }

    // Método genérico para obtener top N más recientes
    public List<Libro> topNMasRecientes(int n) {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(Comparator.comparingInt((Libro l) -> l.anio).reversed()); // año descendente
        return copia.subList(0, Math.min(n, copia.size()));
    }

    // Imprimir lista (ayuda visual)
    private static void imprimirLista(List<Libro> lista) {
        if (lista.isEmpty()) {
            System.out.println("(vacío)");
            return;
        }
        for (Libro l : lista) {
            System.out.println("  - " + l);
        }
    }

    // Demo en main
    public static void main(String[] args) {
        CatalogoLibros catalogo = new CatalogoLibros();

        // Datos de prueba
        catalogo.agregar(new Libro("Java Básico", "Juan Pérez", 2015, "111-A"));
        catalogo.agregar(new Libro("POO en Java", "Ana Gómez", 2020, "222-B"));
        catalogo.agregar(new Libro("Spring Boot Avanzado", "Juan Pérez", 2022, "333-C"));
        catalogo.agregar(new Libro("Algoritmos y Estructuras", "Carlos Ruiz", 2018, "444-D"));
        catalogo.agregar(new Libro("Estructuras de Datos", "Ana Gómez", 2023, "555-E"));
        catalogo.agregar(new Libro("Patrones de Diseño", "Laura Núñez", 2019, "666-F"));

        System.out.println("=== Buscar por autor 'Juan Pérez' ===");
        imprimirLista(catalogo.buscarPorAutor("Juan Pérez"));

        System.out.println("\n=== Listar por año ascendente ===");
        imprimirLista(catalogo.listarPorAnioAsc());

        System.out.println("\n=== 5 más recientes ===");
        imprimirLista(catalogo.cincoMasRecientes());

        System.out.println("\n=== Eliminar por ISBN '333-C' ===");
        boolean eliminado = catalogo.eliminarPorISBN("333-C");
        System.out.println("Eliminado? " + eliminado);

        System.out.println("\n=== Lista actualizada (por año asc) ===");
        imprimirLista(catalogo.listarPorAnioAsc());
    }
}
