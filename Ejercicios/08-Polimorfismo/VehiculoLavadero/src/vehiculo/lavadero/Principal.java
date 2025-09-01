package vehiculo.lavadero;
import lavadero.vehiculoclass.*;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        // Método a resolver...
        Lavadero lavadero = new Lavadero(1500,2000,2500);
        
        // Crear vehículos
        Auto auto1 = new Auto("AAA111", (byte) 4, Marcas.FORD, 5);
        Auto auto2 = new Auto("BBB222", (byte) 4, Marcas.FIAT, 4);
        Moto moto1 = new Moto("CCC333", (byte) 2, Marcas.HONDA, 150);
        Camion camion1 = new Camion("DDD444", (byte) 6, Marcas.SCANIA, 12000);
        
        // Agregar vehículos
        System.out.println("Agregando vehículos...");
        System.out.println("Auto1 agregado: " + lavadero.agregar(auto1)); // true
        System.out.println("Auto2 agregado: " + lavadero.agregar(auto2)); // true
        System.out.println("Moto1 agregado: " + lavadero.agregar(moto1)); // true
        System.out.println("Camion1 agregado: " + lavadero.agregar(camion1)); // true
        System.out.println("Auto1 duplicado agregado: " + lavadero.agregar(auto1)); // false

        // Mostrar detalle
        System.out.println("\n--- Detalle del Lavadero ---");
        System.out.println(lavadero.getDetalle());

        // Facturación total
        System.out.println("--- Facturación total ---");
        System.out.println("Total facturado: $" + lavadero.mostrarTotalFacturado());

        // Facturación por tipo
        System.out.println("\n--- Facturación por tipo ---");
        System.out.println("Autos: $" + lavadero.mostrarTotalFacturado(TipoVehiculo.Auto));
        System.out.println("Camiones: $" + lavadero.mostrarTotalFacturado(TipoVehiculo.Camion));
        System.out.println("Motos: $" + lavadero.mostrarTotalFacturado(TipoVehiculo.Moto));

        // Probar remover
        System.out.println("\nRemover auto1: " + lavadero.remover(auto1)); // true
        System.out.println("Remover auto1 otra vez: " + lavadero.remover(auto1)); // false

        // Mostrar detalle final
        System.out.println("\n--- Detalle final del Lavadero ---");
        System.out.println(lavadero.getDetalle());
    }

}