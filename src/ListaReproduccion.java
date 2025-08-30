import java.util.LinkedList;
import java.util.ListIterator;

class Cancion {
    String nombre;
    public Cancion(String n){nombre=n;}
    public String toString(){return nombre;}
}

public class ListaReproduccion {
    public static void main(String[] args) {
        LinkedList<Cancion> playlist = new LinkedList<>();
        playlist.add(new Cancion("Song1"));
        playlist.add(new Cancion("Song2"));
        playlist.add(new Cancion("Song3"));

        ListIterator<Cancion> cursor = playlist.listIterator();
        System.out.println("Reproduciendo: " + cursor.next());
        System.out.println("Reproduciendo: " + cursor.next());
        System.out.println("Volver atrás: " + cursor.previous());

        // mover Song3 al inicio
        Cancion song3 = playlist.remove(2);
        playlist.addFirst(song3);
        System.out.println("Nueva lista: " + playlist);
    }
}
