import java.math.BigDecimal;
import java.util.TreeMap;

public class TarifasPeaje {
    public static void main(String[] args) {
        TreeMap<Integer, BigDecimal> tarifas = new TreeMap<>();
        tarifas.put(1000, new BigDecimal("5000"));
        tarifas.put(2000, new BigDecimal("10000"));
        tarifas.put(3000, new BigDecimal("15000"));

        int pesoVehiculo = 2500;
        BigDecimal tarifa = tarifas.floorEntry(pesoVehiculo).getValue();

        System.out.println("Peso: " + pesoVehiculo + " => Tarifa: $" + tarifa);
    }
}

