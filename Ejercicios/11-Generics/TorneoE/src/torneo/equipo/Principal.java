package torneo.equipo;

import java.time.LocalDateTime;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        // Método a resolver...\
        Torneo torneoFutbol = new Torneo("Torneo Futbol");
        Torneo torneoBasquet = new Torneo("Torneo Basquet");
        
        EquipoFutbol equipof1 = new EquipoFutbol("madrid", LocalDateTime.MIN);
        EquipoFutbol equipof2 = new EquipoFutbol("barca", LocalDateTime.MIN);
        EquipoFutbol equipof3 = new EquipoFutbol("athelic", LocalDateTime.MIN);
        
        EquipoBasquet equipob1 = new EquipoBasquet("lakers", LocalDateTime.MIN);
        EquipoBasquet equipob2 = new EquipoBasquet("cleveland", LocalDateTime.MIN);
        EquipoBasquet equipob3 = new EquipoBasquet("warrios", LocalDateTime.MIN);
        
        
        torneoFutbol.agregar(equipof1);
        torneoFutbol.agregar(equipof2);
        torneoFutbol.agregar(equipof3);
        torneoFutbol.agregar(equipof1);
        
        torneoBasquet.agregar(equipob1);
        torneoBasquet.agregar(equipob2);
        torneoBasquet.agregar(equipob3);
        torneoBasquet.agregar(equipob2);
        
        System.out.println(torneoBasquet.mostrar());
        System.out.println(torneoFutbol.mostrar());
        
        torneoFutbol.jugarPartido();
        torneoBasquet.jugarPartido();
        torneoFutbol.jugarPartido();
        
        
    }

}