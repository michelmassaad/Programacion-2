package lavadero.vehiculoclass;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Moto extends Vehiculo {

    protected float cilindrada;

    public Moto(String patente, Byte cantidadRuedas, Marcas marca, float cilindrada) {
        // Constructor a resolver...
        super(patente,cantidadRuedas,marca);
        this.cilindrada = cilindrada;
    }

    @Override
    public String mostrar() {
        // Método a resolver...
        return datosVehiculo()+ "\nCilindrada"+ cilindrada;
    }
}