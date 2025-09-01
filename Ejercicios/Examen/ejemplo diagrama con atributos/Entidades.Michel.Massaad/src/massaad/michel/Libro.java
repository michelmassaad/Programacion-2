package massaad.michel;

import java.util.Random;

public class Libro {

    protected Autor autor;
    protected int cantidadDePaginas;
    protected String titulo;
    protected float precio;
    protected static Random generadorDePaginas;
    
    static{
        generadorDePaginas = new Random();
    }

    public Libro(String titulo, float precio, Autor autor) {
        // Constructor a resolver...
        this.titulo = titulo;
        this.precio = precio;
        this.autor = autor;
        this.cantidadDePaginas = 0;
    }

    public Libro(String titulo, float precio, String nombre, String apellido) {
        // Constructor a resolver...
        this.titulo = titulo;
        this.precio = precio;
        this.autor = new Autor(nombre,apellido);
    }

    public int getCantidadDePaginas() {
        // Método a resolver...
        if (cantidadDePaginas == 0) {
            cantidadDePaginas = generadorDePaginas.nextInt(882) + 31;
        }
        return cantidadDePaginas;
    }

    public float getPrecio() {
        // Método a resolver...
        return precio;
    }

    private static String mostrar(Libro libro) {
        // Método a resolver...
        return "\nTitulo: " + libro.titulo 
             + "\nPrecio: " + libro.precio 
             + "\nAutor: " + libro.autor.getNombreApellido()
             + "\nPaginas: " + libro.getCantidadDePaginas();
    }

    public static boolean sonIguales(Libro l1, Libro l2) {
        // Método a resolver...
        return l1.titulo.equals(l2.titulo)&& Autor.sonIguales(l1.autor,l2.autor);
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        if (obj instanceof Libro libro){
            return sonIguales(this,libro);
        }
        return false;
    }

    @Override
    public String toString() {
        // Método a resolver...
        return mostrar(this);
    }

}