package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Novela extends Libro {

    public Genero genero;

    public Novela(String titulo, float precio, Autor autor, Genero genero) {
        // Constructor a resolver...
        super(titulo,precio,autor);
        this.genero = genero;
    }

    @Override
    public String toString() {
        return super.toString() + "\nGénero: " + genero;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Novela novela){
            return super.equals(novela) && this.genero == novela.genero;
        }
        return false;
    }     

}