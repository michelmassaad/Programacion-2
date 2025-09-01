package serializacion;

import java.io.Serializable;

/**
 *
 * @author maxin
 */
// Clase serializable
class Persona implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona [nombre=" + this.nombre + ", edad=" + this.edad + "]";
    }
}
