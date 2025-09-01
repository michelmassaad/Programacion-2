package futbol;

import futbolLibrary.*;

public class Principal {

    public static void main(String[] args) {
        // creo jugadores
        Jugador j1 = new Jugador(123,"Messi",15,20);        
        Jugador j2 = new Jugador(456,"Ronaldo",20,15);
        Jugador j3 = new Jugador(123,"Messi",10,10);        
        Jugador j4 = new Jugador(500,"Neymar",30,13);        
        Jugador j5 = new Jugador(800,"Rodri",16,12);        
        Jugador j6 = new Jugador(456,"Ronaldo",17,11);        

        //creo equipos
        Equipo equipo = new Equipo(3, "Real Madrid");
        
        //Agrego jugadores al equipo 
        Equipo.add(equipo, j1);
        Equipo.add(equipo, j2);
        Equipo.add(equipo, j3);
        Equipo.add(equipo, j4);
        Equipo.add(equipo, j5);
        Equipo.add(equipo, j6);
        
        //muestro jugadores
//        for (Jugador j: equipo.jugadores){
//            System.out.println(j.mostrarDatos());
//        }

        for (int i = 0; i < equipo.jugadores.size(); i++) {
            Jugador jugador = equipo.jugadores.get(i); // Usamos get() para acceder a los elementos de ArrayList
            System.out.println(jugador.mostrarDatos()); // Suponiendo que tienes un método mostrarDatos en la clase Jugador
        }

    }
}