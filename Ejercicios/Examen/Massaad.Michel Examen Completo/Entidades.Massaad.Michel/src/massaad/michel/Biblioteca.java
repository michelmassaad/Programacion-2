package massaad.michel;

import java.util.ArrayList;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Biblioteca {

    private int capacidad;
    private ArrayList<Libro> libros;

    public Biblioteca() {
        // Constructor a resolver...
        this.capacidad = 3;
        this.libros = new ArrayList<>();
    }

    public Biblioteca(int capacidad) {
        // Constructor a resolver...
        this();
        this.capacidad = capacidad;
    }

    public boolean sonIguales(Libro libro) {
        // Método a resolver...
        for (Libro l : libros) {
            if (l.equals(libro)) {
                return true;
            }
        }
        return false;
    }

    public void agregar(Libro libro1) {
        // Método a resolver...
        if(libros.size() == capacidad){
            System.out.println("No hay mas lugar en la biblioteca");
        }else if (sonIguales(libro1)){
                System.out.println("El libro ya esta en la biblioteca");
        }else{
            libros.add(libro1);
        }
    }
    
    private double getPrecio(PrecioLibro tipo) {
        // Método a resolver...
        double total = 0;
        
        for(Libro libro: libros){
            if (tipo == PrecioLibro.MANUALES && libro instanceof Manual){
                total += libro.getPrecio();
            }else if (tipo == PrecioLibro.NOVELAS && libro instanceof Novela){
                total += libro.getPrecio();
            }
        }
        return total;
    }

    public double getPrecioDeManuales() {
        // Método a resolver...
        return getPrecio(PrecioLibro.MANUALES);
    }

    public double getPrecioDeNovelas() {
        // Método a resolver...
        return getPrecio(PrecioLibro.NOVELAS);
    }

    public double getPrecioTotal() {
        // Método a resolver...
        double total = 0;
        for (Libro libro: libros){
            total += libro.getPrecio();
        }
        return total;
    }

    public static String mostrar(Biblioteca biblioteca) {
        // Método a resolver...
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca con capacidad: ").append(biblioteca.capacidad).append("\n");
        sb.append("Total manuales: ").append(biblioteca.getPrecioDeManuales()).append("\n");
        sb.append("Total novelas: ").append(biblioteca.getPrecioDeNovelas()).append("\n");
        sb.append("Total: ").append(biblioteca.getPrecioTotal()).append("\n");
        
        for (Libro libro : biblioteca.libros) {
            sb.append(libro.toString()).append("\n");
        }
        return sb.toString();
    }

}