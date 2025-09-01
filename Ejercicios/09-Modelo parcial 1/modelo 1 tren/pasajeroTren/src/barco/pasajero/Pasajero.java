package barco.pasajero;

import java.util.Objects;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Pasajero {

    private String apellido;
    private String nombre;
    private Rangos rango;

    public Pasajero() {
        // Constructor a resolver...
        this.apellido = "SIN APELLIDO";
        this.nombre = "SIN NOMBRE";
        this.rango = Rangos.CLIENTE;
    }

    public Pasajero(String apellido) {
        // Constructor a resolver...
        this.apellido = apellido;
        this.nombre = "SIN NOMBRE";
        this.rango = Rangos.CLIENTE;
    }

    public Pasajero(String apellido, String nombre) {
        // Constructor a resolver...
        this.apellido = apellido;
        this.nombre = nombre;
        this.rango = Rangos.CLIENTE;
    }

    public Pasajero(String apellido, String nombre, Rangos rango) {
        // Constructor a resolver...
        this.apellido = apellido;
        this.nombre = nombre;
        this.rango = rango;
    }

    public String getApellido() {
        // Método a resolver...
        return this.apellido;
    }

    public String getNombre() {
        // Método a resolver...
        return this.nombre;
    }

    public Rangos getRango() {
        // Método a resolver...
        return this.rango;
    }

    public static boolean sonIguales(Pasajero pasajero1, Pasajero pasajero2) {
        // Método a resolver...
        return pasajero1.nombre.equals(pasajero2.nombre) && pasajero1.apellido.equals(pasajero2.apellido)&& 
                pasajero1.rango == pasajero2.rango;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Apellido: ").append(apellido)
          .append("\nNombre: ").append(nombre)
          .append("\nRango: ").append(rango);
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Pasajero)) return false;
        Pasajero otro = (Pasajero) obj;
        return this.apellido.equals(otro.apellido) &&
               this.nombre.equals(otro.nombre);
    }

    @Override
    public int hashCode() {
        // Método a resolver...
        return Objects.hashCode(toString());
    }

}