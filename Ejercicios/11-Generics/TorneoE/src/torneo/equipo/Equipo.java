package torneo.equipo;

import java.time.LocalDateTime;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Equipo {

    public String nombre;
    public LocalDateTime fechaCreacion;

    public Equipo(String nombre, LocalDateTime fechaCreacion) {
        // Constructor a resolver...
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
    }

    public boolean sonIguales(Equipo equipo1, Equipo equipo2) {
        // Método a resolver...
        return equipo1.nombre.equals(equipo2.nombre) && equipo1.fechaCreacion.equals(equipo2.fechaCreacion) ;
    }

    public String getFicha() {
        // Método a resolver...
        return "[" + this.nombre + "]" + "fundado el [" + this.fechaCreacion + "]";
    }

}