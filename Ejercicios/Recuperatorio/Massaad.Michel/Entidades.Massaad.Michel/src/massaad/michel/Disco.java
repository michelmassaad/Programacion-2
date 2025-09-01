package massaad.michel;

import java.util.Random;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Disco {

    protected Artista artista;
    protected int anioLanzamiento;
    protected String titulo;
    protected float precio;
    protected static Random generadorDeAnio;

    static {
        generadorDeAnio = new Random();
    }

    public Disco(String titulo, float precio, Artista artista) {
        // Constructor a resolver...
        this.titulo = titulo;
        this.precio = precio;
        this.artista = artista;
    }

    public Disco(String titulo, float precio, String nombre, String genero) {
        // Constructor a resolver...
        this.titulo = titulo;
        this.precio = precio;
        this.artista = new Artista(nombre,genero);
    }

    public int getAnioLanzamiento() {
        // Método a resolver...
        if (anioLanzamiento == 0){
            anioLanzamiento = generadorDeAnio.nextInt(2025-1950)+1950;
        }
        return anioLanzamiento;
    }

    public float getPrecio() {
        // Método a resolver...
        return this.precio;
    }

    protected static String mostrar(Disco disco) {
        // Método a resolver...
        return "\nTitulo: " + disco.titulo + ","
             + "Artista: " + disco.artista.getNombreGenero() + ","
             + "Año: " + disco.getAnioLanzamiento() + ","
             + "Precio: " + disco.precio;
    }

    public static boolean sonIguales(Disco d1, Disco d2) {
        // Método a resolver...
        return d1.titulo.equals(d2.titulo) && Artista.sonIguales(d1.artista, d2.artista);
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        if (obj instanceof Disco disco ) {
            return Disco.sonIguales(this, disco);
        }
        return false;
    }

    @Override
    public String toString() {
        // Método a resolver...
        return mostrar(this);
    }

}