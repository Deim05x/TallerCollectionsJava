import java.util.LinkedHashSet;

class Curso {
    String nombre;

    public Curso(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Curso)) return false;
        Curso otro = (Curso) obj;
        return this.nombre.equals(otro.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}

public class FavoritosCursos {
    public static void main(String[] args) {
        LinkedHashSet<Curso> favoritos = new LinkedHashSet<>();
        favoritos.add(new Curso("Java"));
        favoritos.add(new Curso("Python"));
        favoritos.add(new Curso("SQL"));
        favoritos.add(new Curso("Java")); // duplicado

        System.out.println("Favoritos iniciales: " + favoritos);

        favoritos.remove(new Curso("Python"));
        favoritos.add(new Curso("Ciberseguridad"));
        favoritos.add(new Curso("Python")); // vuelve a entrar

        System.out.println("Favoritos finales: " + favoritos);
    }
}
