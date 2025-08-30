import java.util.*;

class Lote { String nombre; public Lote(String n){nombre=n;} public String toString(){return nombre;} }

public class ProcesamientoLotes {
    public static void main(String[] args) {
        ArrayDeque<Lote> cola = new ArrayDeque<>();
        cola.addLast(new Lote("Lote1"));
        cola.addLast(new Lote("Lote2"));
        cola.addFirst(new Lote("Urgente"));

        while(!cola.isEmpty()){
            System.out.println("Procesando: " + cola.pollFirst());
        }
    }
}
