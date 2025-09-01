package torneo.equipo;

import java.util.ArrayList;
import java.util.Random;

public class Torneo<T extends Equipo> {

    public String nombre;
    public ArrayList<T> equipos;
    
    public Torneo(String nombre){
        this.nombre = nombre;
        this.equipos = new ArrayList<>();
    }

    @Override
    public boolean equals(Object obj) {
        // Método a resolver...
        return obj instanceof Equipo && this.nombre.equals(((Equipo) obj).nombre);
    }

    public void agregar(Equipo equipo) {
        // Método a resolver...
        if (!equipos.contains(equipo)){
            equipos.add((T) equipo);
        }
    }

    public String mostrar() {
        // Método a resolver...
        String respuesta = "";
        for (T equipo : equipos) {
            respuesta += "\nnombre: " + equipo.nombre + " Fecha" + equipo.fechaCreacion;
        }
        return respuesta;
    }

    private String calcularPartido(T e1, T e2) {
        // Método a resolver...
        Random random = new Random();
        
        int resultado1 = random.nextInt(6);
        int resultado2 = random.nextInt(6);
        
        return "[" + e1.nombre + "][" + resultado1 + "] – [" + resultado2 + "][" + e2.nombre + "]";
    }

    public void jugarPartido() {
        // Método a resolver...
        Random random = new Random();
        int equipo1;
        int equipo2;
        
        if (equipos.size()<2){
            System.out.println("No se puede");
            
        }else{
            equipo1 = random.nextInt(equipos.size());
            equipo2 = random.nextInt(equipos.size());
            
            while(equipo1 == equipo2){
            equipo2 = random.nextInt(equipos.size());
            }
        
            System.out.println(calcularPartido(equipos.get(equipo1), equipos.get(equipo2)));
        }
    }
}