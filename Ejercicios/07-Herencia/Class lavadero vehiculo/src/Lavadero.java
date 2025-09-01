import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Lavadero {

    private float precioAuto;
    private float precioCamion;
    private float precioMoto;
    private ArrayList<Vehiculo> vehiculos;

    Lavadero() {
        // Constructor a resolver...
        this.vehiculos = new ArrayList<>();
    }
    
    Lavadero(Vehiculo vehiculos, float precioAuto, float precioCamion, float precioMoto) {
        // Constructor a resolver...
        this();
        this.precioAuto = precioAuto;
        this.precioCamion = precioCamion;
        this.precioMoto = precioMoto;
    }

    public String getDetalle() {
        // Método a resolver...
        String mensaje = "Detalle" + this.precioAuto + this.precioCamion + this.precioMoto;
        for (Vehiculo lista: this.vehiculos){
            mensaje += lista;
        }
        return mensaje;
    }

    public ArrayList<Vehiculo> getVehiculos() {
        // Método a resolver...
        return this.vehiculos;
    }

    public Double mostrarTotalFacturado() {
        // Método a resolver...
        double total = 0;
        for (Vehiculo lista: this.vehiculos){
            if(lista instanceof Auto){
                total += this.precioAuto;
            }else if(lista instanceof Moto){
                total += this.precioMoto;
            }else if(lista instanceof Camion){
                total += this.precioCamion;
            }
        }
        return total;
    }

    public Double mostrarTotalFacturado(Vehiculo vehiculo1) {
        // Método a resolver...
        double total =0;
        for (Vehiculo lista: this.vehiculos){
            if(vehiculo1 instanceof Auto && lista instanceof Auto){
                total += this.precioAuto;
            }else if(vehiculo1 instanceof Moto && lista instanceof Moto){
                total += this.precioMoto;
            }else if(vehiculo1 instanceof Camion && lista instanceof Camion){
                total += this.precioCamion;
            }
        }
        return total;
    }

    public Boolean sonIguales(Lavadero lavadero1, Vehiculo vehiculo2) {
        // Método a resolver...
        return false;
    }

    public Boolean agregar(Vehiculo vehiculo1) {
        // Método a resolver...
        return false;
    }

    public Boolean remover(Vehiculo vehiculo1) {
        // Método a resolver...
        return false;
    }

}