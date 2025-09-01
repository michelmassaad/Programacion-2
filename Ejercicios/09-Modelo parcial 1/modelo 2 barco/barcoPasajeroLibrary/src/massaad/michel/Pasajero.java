package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Pasajero {

    public String apellido;
    public String nombre;
    public Rangos rango;

    public Pasajero(String apellido, String nombre, Rangos rango) {
        // Constructor a resolver...
        this.apellido = apellido;
        this.nombre = nombre;
        this.rango = rango;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + rango + ")";
    }

}