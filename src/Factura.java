import java.util.LinkedHashMap;

class Detalle {
    String nombre;
    int cantidad;
    double precio;

    public Detalle(String nombre, int cantidad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public double subtotal() {
        return cantidad * precio;
    }

    @Override
    public String toString() {
        return nombre + " x" + cantidad + " = $" + subtotal();
    }
}

public class Factura {
    public static void main(String[] args) {
        LinkedHashMap<String, Detalle> factura = new LinkedHashMap<>();

        agregarProducto(factura, "A001", "Leche", 3000);
        agregarProducto(factura, "A002", "Pan", 2000);
        agregarProducto(factura, "A001", "Leche", 3000);

        double total = 0;
        for (Detalle d : factura.values()) {
            System.out.println(d);
            total += d.subtotal();
        }
        System.out.println("Total: $" + total);
    }

    static void agregarProducto(LinkedHashMap<String, Detalle> f, String codigo, String nombre, double precio) {
        f.putIfAbsent(codigo, new Detalle(nombre, 0, precio));
        f.get(codigo).cantidad++;
    }
}
