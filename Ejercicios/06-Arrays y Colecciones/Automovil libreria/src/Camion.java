

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Camion extends Automovil {

    public int pesoCarga;

    public Camion(short cantidadRuedas, short cantidadPuertas, Colores color, short cantidadMarchas, int cantidadPasajeros, int pesoCarga) {
        // Constructor a resolver...
        super(cantidadRuedas,cantidadPuertas,color,cantidadMarchas,cantidadPasajeros);
        this.pesoCarga = pesoCarga;
    }
}