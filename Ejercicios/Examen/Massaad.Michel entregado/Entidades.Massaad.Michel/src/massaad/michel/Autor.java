package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Autor {

    private String nombre;
    private String apellido;

    public Autor(String nombre, String apellido) {
        // Constructor a resolver...
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public static boolean sonIguales(Autor autor1, Autor autor2) {
        // Método a resolver...
        return autor1.nombre.equals(autor2.nombre) && autor1.apellido.equals(autor2.apellido);
    }

    public String getNombreApellido() {
        // Método a resolver...
        return this.nombre + " - " + this.apellido;
    }
}