package barco.pasajero;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Tren {

    protected int cantidadMaximaPasajeros;
    protected String destino;
    protected boolean motorEncendido;

    public Tren(int cantidadMaximaPasajeros, String destino) {
        // Constructor a resolver...
        this.cantidadMaximaPasajeros = cantidadMaximaPasajeros;
        this.destino = destino;
        this.motorEncendido = false;        
    }

    public int getCantidadMaximaPasajeros() {
        // Método a resolver...
        return this.cantidadMaximaPasajeros;
    }

    public boolean getMotorEncendido() {
        // Método a resolver...
        return this.motorEncendido;
    }

    public void setMotorEncendido(boolean motorEncendido) {
        // Método a resolver...
        this.motorEncendido = motorEncendido;
    }

    public String getDestino() {
        // Método a resolver...
        return this.destino.toUpperCase();
    }

    public abstract ArrayList<Pasajero> getPasajeros();

    public void agregar(Pasajero pasajero) {
        // Método a resolver...
         ArrayList<Pasajero> pasajeros = getPasajeros();

        if (pasajeros.size() >= this.cantidadMaximaPasajeros) {
            System.out.println("No se puede agregar. Tren lleno.");
            return;
        }

        if (pasajeros.contains(pasajero)) {
            System.out.println("El pasajero ya está en el tren.");
            return;
        }

        pasajeros.add(pasajero);
    }

    public static boolean sonIguales(Pasajero pasajero, Tren tren) {
        for (Pasajero p : tren.getPasajeros()) {
            if (Pasajero.sonIguales(p, pasajero)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nDestino: ").append(getDestino())
          .append("\nCapacidad Máxima: ").append(cantidadMaximaPasajeros)
          .append("\nMotor Encendido: ").append(motorEncendido)
          .append("\nPasajeros:\n");

//        for (Pasajero p : getPasajeros()) {
//            sb.append(p).append("\n");
//        }

        return sb.toString();
    }

}