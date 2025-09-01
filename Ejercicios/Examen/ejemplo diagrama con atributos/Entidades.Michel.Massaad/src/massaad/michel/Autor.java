package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Autor  {

    private String nombre;
    private String apellido;

    public Autor(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public static boolean sonIguales(Autor a, Autor b) {
        // Método a resolver...
        return a.nombre.equals(b.nombre) && a.apellido.equals(b.apellido);
    }

    public String getNombreApellido() {
        // Método a resolver...
        return nombre + " - " + apellido;
    }

}