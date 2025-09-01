package massaad.michel;

import java.util.ArrayList;

public class TiendaMusica {

    private int capacidad;
    private ArrayList<Disco> discos;

    public TiendaMusica() {
        // Constructor a resolver...
        this.capacidad = 5;
        this.discos = new ArrayList<>();
    }

    public TiendaMusica(int capacidad) {
        // Constructor a resolver...
        this();
        this.capacidad = capacidad;
    }

    public boolean sonIguales(Disco d) {
        // Método a resolver...
        return discos.contains(d);
    }

    public void agregar(Disco d) {
        // Método a resolver...
        if(discos.size() == capacidad){
            System.out.println("No hay mas lugar en la Tienda");
        }else if (sonIguales(d)){
                System.out.println("El disco ya existe en la tienda");
        }else{
            discos.add(d);
        }
    }

    private double getPrecio(TipoDisco tipo) {
        // Método a resolver...
        double total = 0;
        
        for (Disco disco : discos) {
            if (tipo == TipoDisco.CDS && disco instanceof CD){
                total += disco.getPrecio();
            }else if (tipo == TipoDisco.VINILOS && disco instanceof Vinilo){
                total += disco.getPrecio();
            }
        }
        return total;
    }

    public double getPrecioDeVinilos() {
        // Método a resolver...
        return getPrecio(TipoDisco.VINILOS);
    }

    public double getPrecioDeCDs() {
        // Método a resolver...
        return getPrecio(TipoDisco.CDS);
    }

    public double getPrecioTotal() {
        // Método a resolver...
        double total = 0;
        for (Disco disco : discos){
            total += disco.getPrecio();
        }
        return total;
    }

    public static String mostrar(TiendaMusica tiendamusica) {
        // Método a resolver...
        StringBuilder sb = new StringBuilder();
        sb.append("Tienda Musica: ").append("\n");
        sb.append("Capacidad: ").append(tiendamusica.capacidad).append("\n");

        
        for (Disco disco : tiendamusica.discos) {
            sb.append(disco.toString()).append("\n");
        }
        
        sb.append("\nPrecio total de vinilos: ").append(tiendamusica.getPrecioDeVinilos()).append("\n");
        sb.append("Precio total de CDs: ").append(tiendamusica.getPrecioDeCDs()).append("\n");
        sb.append("Precio total de la tienda: ").append(tiendamusica.getPrecioTotal()).append("\n");
        
        return sb.toString();
    }

}