package empresa.logistica;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class DronDeEntrega extends DispositivoElectronico implements TransportadorDePaquete {

    @Override
    public void encender() {
        // Método a resolver...
        System.out.println("Encendiendo el Dron de Entrega");
    }

    @Override
    public void transportarPaquete(String destino) {
        System.out.println("Transportar Paquete a "+ destino); 
    }

}