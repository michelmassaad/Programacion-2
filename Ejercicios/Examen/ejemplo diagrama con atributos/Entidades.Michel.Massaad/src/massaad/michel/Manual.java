package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Manual extends Libro {

    private Tipo tipo;

    public Manual(String titulo, float precio, String nombre,String apellido, Tipo tipo) {
        // Constructor a resolver...
        super(titulo,precio,nombre,apellido);
        this.tipo = tipo;
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        if(obj instanceof Manual manual){
            return super.equals(obj) && this.tipo == manual.tipo;
        }
        return false;
    }

    @Override
    public String toString() {
        // Método a resolver...
        return super.toString() + "\nTipo: " + tipo;
    }

}