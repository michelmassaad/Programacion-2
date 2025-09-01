package empresa.logistica;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class CamionDeReparto extends Vehiculo implements TransportadorDePaquete {

    public void conducirRapido() {
        // Método a resolver...
        System.out.println("El camión está entregando el paquete a gran velocidad");
    }

    @Override
    public void transportarPaquete(String destino) {
        System.out.println("Transportar a " + destino); 
    }

}