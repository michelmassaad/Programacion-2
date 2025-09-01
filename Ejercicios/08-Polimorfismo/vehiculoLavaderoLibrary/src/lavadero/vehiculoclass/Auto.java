package lavadero.vehiculoclass;



/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Auto extends Vehiculo {

    protected int cantidadAsientos;

    public Auto(String patente, Byte cantidadRuedas, Marcas marca, int cantidadAsientos) {
        // Constructor a resolver...
        super(patente,cantidadRuedas,marca);
        this.cantidadAsientos = cantidadAsientos;
    }

    @Override
    public String mostrar() {
        // Método a resolver...
        return datosVehiculo()+ "\nCantidadAsientos: " + cantidadAsientos;
    }
}