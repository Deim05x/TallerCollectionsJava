import java.util.*;

class Trabajo {
    String nombre;
    int tamano;
    long timestamp;
    public Trabajo(String n,int t,long ts){nombre=n;tamano=t;timestamp=ts;}
    public String toString(){return nombre+" ("+tamano+")";}
}

public class Impresiones {
    public static void main(String[] args) {
        PriorityQueue<Trabajo> cola = new PriorityQueue<>(
            Comparator.comparingInt((Trabajo t)->t.tamano)
                      .thenComparingLong(t->t.timestamp)
        );

        cola.add(new Trabajo("Doc1",50,System.currentTimeMillis()));
        cola.add(new Trabajo("Doc2",10,System.currentTimeMillis()+1));
        cola.add(new Trabajo("Doc3",10,System.currentTimeMillis()+2));

        while(!cola.isEmpty()) {
            System.out.println("Imprimiendo: " + cola.poll());
        }
    }
}

