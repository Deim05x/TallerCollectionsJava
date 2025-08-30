import java.util.*;

public class IndiceInvertido {
    public static void main(String[] args) {
        HashMap<String, TreeSet<Integer>> indice = new HashMap<>();

        agregar(indice,"java",1);
        agregar(indice,"java",3);
        agregar(indice,"poo",2);
        agregar(indice,"java",2);

        System.out.println("Páginas de 'java': " + indice.get("java"));
    }

    static void agregar(HashMap<String, TreeSet<Integer>> indice, String palabra, int pagina) {
        indice.computeIfAbsent(palabra, k -> new TreeSet<>()).add(pagina);
    }
}
