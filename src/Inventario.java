import java.util.HashMap;

class Producto {
    String nombre;
    double precio;
    int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return nombre + " $" + precio + " (stock: " + stock + ")";
    }
}

public class Inventario {
    public static void main(String[] args) {
        HashMap<String, Producto> inventario = new HashMap<>();
        inventario.put("P001", new Producto("Martillo", 20, 10));
        inventario.put("P002", new Producto("Clavos", 5, 0));

        System.out.println("Consultar precio P001: $" + inventario.get("P001").precio);

        inventario.get("P001").stock -= 2;

        System.out.println("Faltantes:");
        for (Producto p : inventario.values()) {
            if (p.stock == 0) System.out.println(p);
        }
    }
}

