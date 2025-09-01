
public class Auto extends Vehiculo {

    protected int cantidadAsientos;
    protected float tara;
    protected float cilindrada;

    public Auto(String patente, Byte cantidadRuedas, Marcas marca, int cantidadAsientos, float tara, float cilindrada) {
        // Constructor a resolver...
        super(patente,cantidadRuedas,marca);
        this.cantidadAsientos = cantidadAsientos;
        this.tara = tara;
        this.cilindrada = cilindrada;
    }

    @Override
    public String mostrar() {
        // Método a resolver...
        return super.mostrar() + this.cantidadAsientos + this.tara + this.cilindrada;
    }

}