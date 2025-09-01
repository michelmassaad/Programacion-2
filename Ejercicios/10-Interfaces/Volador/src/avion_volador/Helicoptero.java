/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package avion_volador;

/**
 *
 * @author miche
 */
public class Helicoptero implements Volador {

    @Override
    public void despegar() {
        System.out.println("Despejando el Helicoptero");
    }

    @Override
    public void aterrizar() {
        System.out.println("Aterriza el Helicoptero");
    }
    
}
