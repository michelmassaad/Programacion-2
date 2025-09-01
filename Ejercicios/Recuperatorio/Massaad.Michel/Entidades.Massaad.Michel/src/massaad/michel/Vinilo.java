package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Vinilo extends Disco {

    public Velocidad velocidad;

    public Vinilo(String titulo, float precio, String nombre ,String generoMusical, Velocidad velocidad) {
        // Constructor a resolver...
        super(titulo,precio,nombre,generoMusical);
        this.velocidad = velocidad;
    }

    @Override
    public String toString() {
        // Método a resolver...
        return super.toString() + "\nVelocidad: " + velocidad;
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        if (obj instanceof Vinilo vinilo){
            return super.equals(vinilo) && this.velocidad == vinilo.velocidad;
        }
        return false;
    }

}