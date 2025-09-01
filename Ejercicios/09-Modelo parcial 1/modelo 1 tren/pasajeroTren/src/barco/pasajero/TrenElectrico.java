package barco.pasajero;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class TrenElectrico extends Tren {

    protected ArrayList<Pasajero> pasajeros;

    public TrenElectrico(int cantidadMaximaPasajeros, String destino) {
        // Constructor a resolver...
        super(cantidadMaximaPasajeros, destino);
        this.pasajeros = new ArrayList<>();
    }

    @Override
    public ArrayList<Pasajero> getPasajeros() {
        // Método a resolver...
        return this.pasajeros;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tren Electrico\n");
        sb.append(super.toString()); // incluye destino, capacidad, motor, pasajeros
        return sb.toString();
    }

}