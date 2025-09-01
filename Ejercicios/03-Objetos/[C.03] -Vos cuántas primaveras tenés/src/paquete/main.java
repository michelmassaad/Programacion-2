package paquete;
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**

 */
public class main {

    public static void main(String[] args) {
        
        Persona persona1 = new Persona("Michel",LocalDate.of(2001,11,26),9658426);        
        Persona persona2 = new Persona("Juan",LocalDate.of(2009,01,15),1236426);
        Persona persona3 = new Persona("Pedro",LocalDate.of(1996,10,06),8528426);

        System.out.println(persona1.mostrar());
        System.out.println(persona1.esMayorDeEdad());
        
        System.out.println(persona2.mostrar());
        System.out.println(persona2.esMayorDeEdad());
        
        System.out.println(persona3.mostrar());
        System.out.println(persona3.esMayorDeEdad());
        
        
        
    }
    
}
