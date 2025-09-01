package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Novela extends Libro {

    private Genero genero;

    public Novela(String titulo, float precio, Autor autor, Genero genero) {
        // Constructor a resolver...
        super(titulo,precio,autor);
        this.genero = genero;
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        if(obj instanceof Novela novela){
            return super.equals(obj) && this.genero == novela.genero;
        }
        return false;
    }

    @Override
    public String toString() {
        // Método a resolver...
        return super.toString() + "\nGenero: " + genero;
    }

}