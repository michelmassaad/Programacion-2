package futbolLibrary;



/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Jugador {

    public int dni;
    public String nombre;
    public int partidosJugados;
    public float promedioGoles;
    public int totalGoles;

    private Jugador() {
        // Constructor a resolver...
        this.dni = 0;
        this.nombre = "";
        this.partidosJugados = 0;
        this.promedioGoles = 0;
        this.totalGoles = 0;
        }

    public Jugador(int dni, String nombre) {
        // Constructor a resolver...
        this();
        this.dni = dni;
        this.nombre = nombre;
    }

    public Jugador(int dni, String nombre, int partidosJugados, int totalGoles) {
        // Constructor a resolver...
        this(dni,nombre);
        this.partidosJugados = partidosJugados;
        this.totalGoles = totalGoles;
    }

    public float getPromedioGoles() {
        // Método a resolver...
        if (this.partidosJugados == 0) return 0;
        this.promedioGoles = (float)this.totalGoles / this.partidosJugados;
        return this.promedioGoles ;
    }

    public String mostrarDatos() {
        // Método a resolver...
        return "DNI: " + dni + ", Nombre: " + nombre + ", Partidos: " + partidosJugados +
           ", Goles: " + totalGoles + ", Promedio: " + getPromedioGoles();
    }

    public static Boolean sonIguales(Jugador jugador1, Jugador jugador2) {
        // Método a resolver...
        return jugador1.dni == jugador2.dni;
    }

    public static Boolean sonDistintos(Jugador jugador1, Jugador jugador2) {
        // Método a resolver...
        return !sonIguales(jugador1,jugador2);
    }
}