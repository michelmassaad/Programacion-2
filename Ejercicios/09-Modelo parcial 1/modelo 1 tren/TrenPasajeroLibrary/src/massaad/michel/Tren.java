package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Tren {

    protected int cantidadMaximaPasajeros;
    protected String destino;
    protected Boolean motorEncendido;
    Pasajero sinNombre;

    public Tren(int int1, String string2) {
        // Constructor a resolver...
    }

    public int getCantidadMaximaPasajeros() {
        // Método a resolver...
        return 0;
    }

    public Boolean getMotorEncendido() {
        // Método a resolver...
        return false;
    }

    public void setMotorEncendido(Boolean boolean1) {
        // Método a resolver...
    }

    public String getDestino() {
        // Método a resolver...
        return "";
    }

    public abstract Pasajero getPasajeros();

    public static Boolean sonIguales(Pasajero pasajero1, Tren tren2) {
        // Método a resolver...
        return false;
    }

    public void agregar(Pasajero pasajero1) {
        // Método a resolver...
    }

    public String toString() {
        // Método a resolver...
        return "";
    }

}