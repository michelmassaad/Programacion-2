package barco.pasajero;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class TrenBala extends Tren {

    protected int cantidadElectroimanes;
    protected ArrayList<Pasajero> pasajeros;

    public TrenBala(int cantidadMaximaPasajeros, String destino, int cantidadElectroimanes) {
        // Constructor a resolver...
        super(cantidadMaximaPasajeros,destino);
        this.cantidadElectroimanes = cantidadElectroimanes;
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
        sb.append("Tren Bala\n");
        sb.append("Cantidad de electroimanes: ").append(cantidadElectroimanes).append("\n");
        sb.append(super.toString()); // Usa el toString de Tren
        return sb.toString();
    }

}