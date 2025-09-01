package empresa.logistica;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class PersonaMensajera implements TransportadorDePaquete {

    public void entregaAPie() {
        // Método a resolver...
        System.out.println("Entregando A Pie");
    }

    @Override
    public void transportarPaquete(String destino) {
        System.out.println("Transportando a "+ destino);
    }

}