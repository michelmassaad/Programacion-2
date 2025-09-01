package empresa.logistica;

import java.util.ArrayList;

public class EmpresaDeLogistica {

    public ArrayList<TransportadorDePaquete> listaTransportadores;

    public void iniciarEntrega(TransportadorDePaquete lista) {
        // Método a resolver...
        for (TransportadorDePaquete listaT : listaTransportadores) {
            listaT.transportarPaquete("Colombia");
        }
    }

    public void agregarTransportador(TransportadorDePaquete t) {
        // Método a resolver...
    }

}