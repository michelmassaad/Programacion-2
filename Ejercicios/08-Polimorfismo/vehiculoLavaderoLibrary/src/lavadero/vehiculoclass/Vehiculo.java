package lavadero.vehiculoclass;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Vehiculo {

    protected String patente;
    protected Byte cantidadRuedas;
    protected Marcas marca;

    public Vehiculo(String patente, Byte cantidadRuedas, Marcas marca) {
        // Constructor a resolver...
        this.patente = patente;
        this.cantidadRuedas = cantidadRuedas;
        this.marca = marca;
    }

    protected String mostrar() {
        // Método a resolver...
        return datosVehiculo();
    }

    public String datosVehiculo(){
            return "Patente:"+ patente + 
                "\nCantidad Ruedas:" + cantidadRuedas + 
                "\nMarca"+ marca;
    }
    
    
    public static Boolean sonIguales(Vehiculo vehiculo1, Vehiculo vehiculo2) {
        // Método a resolver...
        return vehiculo2.marca == vehiculo1.marca && vehiculo1.patente.equals(vehiculo2.patente);
    }

    public String getPatente() {
        // Método a resolver...
        return this.patente;
    }

    public Marcas getMarcas() {
        // Método a resolver...
        return this.marca;
    }

}