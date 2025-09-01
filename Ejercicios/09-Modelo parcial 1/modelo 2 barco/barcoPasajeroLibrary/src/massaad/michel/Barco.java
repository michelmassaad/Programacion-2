package massaad.michel;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Barco {

    protected int cantMaxPasajeros;
    protected boolean motorEncendido;
    protected String destino;

    public Barco(int cantMaxPasajeros, String destino) {
        // Constructor a resolver...
        this.cantMaxPasajeros = cantMaxPasajeros;
        this.destino = destino;
        this.motorEncendido = false;
    }

    public abstract ArrayList<Pasajero> getPasajeros();

    public String getDestino() {
        // Método a resolver...
        return this.destino;
    }

    public abstract void ingresar(Pasajero pasajero1);

    public boolean encenderMotor() {
        // Método a resolver...
        if(!motorEncendido){
            motorEncendido = true;
            System.out.println("Motor Encendido");
        }
        return motorEncendido;
    }

}