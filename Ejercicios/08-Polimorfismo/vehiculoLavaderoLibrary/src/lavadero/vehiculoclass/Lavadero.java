package lavadero.vehiculoclass;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Lavadero {

    private float precioAuto;
    private float precioCamion;
    private float precioMoto;
    public TipoVehiculo tipoVehiculo;
    private ArrayList<Vehiculo> vehiculos;
    
    
    private Lavadero() {
        // Constructor a resolver...
        this.vehiculos = new ArrayList<>();
    }

    public Lavadero(float precioAuto, float precioCamion, float precioMoto) {
        // Constructor a resolver...
        this();
        this.precioAuto = precioAuto;
        this.precioCamion = precioCamion;
        this.precioMoto = precioMoto;
    }

    public String getDetalle() {
        String detalle = "Precios:\nAuto: " + precioAuto + "\nCamión: " + precioCamion + "\nMoto: " + precioMoto + "\n\nVehículos:\n";
        for (Vehiculo v : vehiculos) detalle += "\n"+ v.mostrar() + "\n";
        return detalle;
    }

    public ArrayList<Vehiculo> getVehiculos() {
        // Método a resolver...
        return vehiculos;
    }

    public Double mostrarTotalFacturado() {
        // Método a resolver...
        double total = 0;  

        for(Vehiculo v: vehiculos ){
            if (v instanceof Auto){
                total += precioAuto;
            }else if(v instanceof Moto){
                total += precioMoto;
            }else if(v instanceof Camion){
                total += precioCamion;
            }
        }
        return total;
    }

    public Double mostrarTotalFacturado(TipoVehiculo tipovehiculo) {
        // Método a resolver...
        double total = 0;
        for (Vehiculo v: vehiculos){
            switch (tipovehiculo) {
                case Auto:
                    if (v instanceof Auto) total += precioAuto;
                    break;
                case Camion:
                    if (v instanceof Camion) total += precioCamion;
                    break;
                case Moto:
                    if (v instanceof Moto) total += precioMoto;
                    break;
            }
        }
        return total;
    }

    public Boolean sonIguales(Vehiculo vehiculo) {
        // Método a resolver...
        for(Vehiculo vehiculoLavadero: vehiculos){
            if (Vehiculo.sonIguales(vehiculoLavadero, vehiculo)){
                return true;
            }
        }
        return false;
    }

    public Boolean agregar(Vehiculo vehiculo) {
        // Método a resolver...
        for (Vehiculo v : vehiculos){
            if(Vehiculo.sonIguales(v, vehiculo)){
                return false; // ya existe
            }
        }
        vehiculos.add(vehiculo);
        return true;
    }

    public Boolean remover(Vehiculo vehiculo) {
        // Método a resolver...
        for (Vehiculo v : vehiculos) {
            if (Vehiculo.sonIguales(v, vehiculo)) {
                vehiculos.remove(v);
                return true;
            }
        }
        return false;
    }
}