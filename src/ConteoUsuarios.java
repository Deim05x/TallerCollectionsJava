import java.util.Hashtable;


public class ConteoUsuarios {
    public static void main(String[] args) {
        Hashtable<String, Integer> accesos = new Hashtable<>();

        accesos.merge("Ana", 1, Integer::sum);
        accesos.merge("Juan", 1, Integer::sum);
        accesos.merge("Ana", 1, Integer::sum);

        System.out.println("Conteos: " + accesos);

        accesos.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(3)
                .forEach(System.out::println);

        System.out.println("Nota: Hashtable es sincronizado, HashMap no lo es.");
    }
}
