package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Manual extends Libro {

    public Tipo tipo;

    public Manual(String titulo, float precio, String nombre,String apellido, Tipo tipo) {
        // Constructor a resolver...
        super(titulo,precio,nombre,apellido);
        this.tipo = tipo;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Manual manual){
            return super.equals(manual) && this.tipo == manual.tipo;
        }
        return false;
    }    
    
    @Override
    public String toString() {
        return super.toString() + "\nTipo: " + tipo;
    }
}