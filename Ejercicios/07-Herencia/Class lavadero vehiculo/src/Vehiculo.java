public class Vehiculo {

    protected String patente;
    protected Byte cantidadRuedas;
    protected Marcas marca;

    protected String mostrar() {
        // Método a resolver...
        return this.patente + this.cantidadRuedas + this.marca ;
    }

    public Vehiculo(String patente, Byte cantidadRuedas, Marcas marca) {
        // Constructor a resolver...
        this.patente = patente;
        this.cantidadRuedas = cantidadRuedas;
        this.marca = marca;
    }

    public static Boolean sonIguales(Vehiculo vehiculo1, Vehiculo vehiculo2) {
        // Método a resolver...
        return vehiculo1.patente.equals(vehiculo2.patente)&& vehiculo1.marca == vehiculo2.marca;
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