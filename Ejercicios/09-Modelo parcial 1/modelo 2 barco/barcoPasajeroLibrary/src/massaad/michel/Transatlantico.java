
package massaad.michel;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Transatlantico extends Barco {

    public ArrayList<Pasajero> pasajeros;

    public Transatlantico(int cantMaxPasajeros, String destino) {
        // Constructor a resolver...
        super(cantMaxPasajeros,destino);
        this.pasajeros = new ArrayList<>();
    }

    @Override
    public ArrayList<Pasajero> getPasajeros() {
        // Método a resolver...
        return pasajeros;
    }

    @Override
    public void ingresar(Pasajero pasajero) {
        // Método a resolver...
        if (pasajeros.size() < cantMaxPasajeros){
            pasajeros.add(pasajero);
            System.out.println("Pasajero agregado al Transatlantico: " + pasajero);
        }else{
            System.out.println("Capacidad maxima en el Transatlantico");
        }
    }
    
    @Override
    public String toString() {
        return "Transatlántico a " + destino + " con pasajeros: " + pasajeros;
    }
    

}