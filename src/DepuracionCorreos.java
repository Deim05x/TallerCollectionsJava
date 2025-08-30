import java.util.*;

public class DepuracionCorreos {
    public static void main(String[] args) {
        Set<String> correos = new HashSet<>(Arrays.asList(
            "a@gmail.com","b@spam.com","c@yahoo.com","d@vetado.com"));

        List<String> dominiosVetados = Arrays.asList("spam.com","vetado.com");

        Iterator<String> it = correos.iterator();
        while (it.hasNext()) {
            String correo = it.next();
            String dominio = correo.substring(correo.indexOf("@")+1);
            if (dominiosVetados.contains(dominio)) {
                it.remove();
            }
        }

        System.out.println("Correos depurados: " + correos);
    }
}
