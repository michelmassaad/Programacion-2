package futbolLibrary;

import java.util.ArrayList;

public class Equipo {

    public int cantidadDeJugadores;
    public String nombre;
    public ArrayList<Jugador> jugadores;

    private Equipo() {
        // Constructor a resolver...
        this.cantidadDeJugadores = 0;
        this.nombre = "";
        this.jugadores = new ArrayList<>();
    }

    public Equipo(int cantidadDeJugadores, String nombre) {
        // Constructor a resolver...
        this();
        this.cantidadDeJugadores = cantidadDeJugadores;
        this.nombre = nombre;
    }

    public static Equipo add(Equipo equipo, Jugador jugador) {
        // Verifica si ya está en la lista
        for (Jugador j : equipo.jugadores) {
            if (Jugador.sonIguales(j, jugador)) {
                return equipo; // Ya existe, no lo agrega
            }
        }
        // Si no está repetido y hay espacio, lo agrega
        if (equipo.jugadores.size() < equipo.cantidadDeJugadores) {
            equipo.jugadores.add(jugador);
        }
        return equipo;
    }

}
