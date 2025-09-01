package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class CD extends Disco {

    public Formato formato;

    public CD(String titulo, float precio, Artista artista, Formato formato) {
        // Método a resolver...
        super(titulo,precio,artista);
        this.formato = formato;
    }

    @Override
    public String toString() {
        // Método a resolver...
        return super.toString() + "\nFormato: " + formato;
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        if (obj instanceof CD cd){
            return super.equals(cd) && this.formato == cd.formato;
        }
        return false;
    }

}