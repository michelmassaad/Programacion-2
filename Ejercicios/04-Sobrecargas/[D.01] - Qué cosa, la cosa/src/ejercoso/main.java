package ejercoso;

import java.time.LocalDateTime;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author miche
 */
public class main {

    /**     * @param args the command line arguments
     */
    public static void main(String[] args) {        // TODO code application logic here
        Cosa obj = new Cosa();
        obj.establecerValor(45);
        obj.establecerValor("Hola");
        obj.establecerValor(LocalDateTime.now());
        
        
        System.out.println(obj.mostrar());
        System.out.println(Cosa.mostrar(obj));
        
    }
}
