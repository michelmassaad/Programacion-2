package paquete;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author miche
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Estudiante estudiante1 = new Estudiante("Michel", "Massaad", "abca");       
        Estudiante estudiante2 = new Estudiante("juan", "das", "iuye");       
        Estudiante estudiante3 = new Estudiante("pedro", "rico", "fgh");       
 
        estudiante1.setNotaPrimerParcial(6);
        estudiante2.setNotaPrimerParcial(5);
        estudiante3.setNotaPrimerParcial(3);
        estudiante1.setNotaSegundoParcial(8);
        estudiante2.setNotaSegundoParcial(10);
        estudiante3.setNotaSegundoParcial(2);
        
        System.out.println(estudiante1.mostrar());
        System.out.println(estudiante2.mostrar());
        System.out.println(estudiante3.mostrar());
        
        
    }
    
}
