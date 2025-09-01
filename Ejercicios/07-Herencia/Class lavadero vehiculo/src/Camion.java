

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Camion extends Vehiculo {

    protected int cantidadAsientos;
    protected float tara;
    protected float cilindrada;

    Camion(String patente, Byte cantidadRuedas, Marcas marca, int cantidadAsientos, float tara, float cilindrada) {
        // Método a resolver...
        super(patente,cantidadRuedas,marca);
        this.cantidadAsientos = cantidadAsientos;
        this.tara = tara;
        this.cilindrada = cilindrada;
    }

    String mostrarCamion() {
        // Método a resolver...
        return super.mostrar() + this.cantidadAsientos + this.tara + this.cilindrada;
    }

}