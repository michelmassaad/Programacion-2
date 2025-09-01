package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Artista {

    private String nombre;
    private String generoMusical;

    public Artista(String nombre, String generoMusical) {
        // Constructor a resolver...
        this.nombre = nombre;
        this.generoMusical = generoMusical;
    }

    public static boolean sonIguales(Artista a1, Artista a2) {
        // Método a resolver...
        return a1.nombre.equals(a2.nombre) && a1.generoMusical.equals(a2.generoMusical);
    }

    public String getNombreGenero() {
        // Método a resolver...
        return nombre + " : " + generoMusical;
    }

}