package lavadero.vehiculoclass;



/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Camion extends Vehiculo {

    protected float tara;

    public Camion(String patente, Byte cantidadRuedas, Marcas marca, float tara) {
        // Constructor a resolver...
        super(patente,cantidadRuedas,marca);
        this.tara = tara;
    }

    @Override
    public String mostrar() {
        // Método a resolver...
        return datosVehiculo()+ "\nTara"+ tara;
    }
}