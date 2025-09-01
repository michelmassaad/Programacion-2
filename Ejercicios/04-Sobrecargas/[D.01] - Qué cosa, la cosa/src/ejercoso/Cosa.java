/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercoso;

import java.time.LocalDateTime;

/**
 *
 * @author miche
 */
public class Cosa {
    private int entero;
    private String cadena;
    private LocalDateTime fecha;
    
    public void establecerValor(int valor){
        this.entero = valor;
    }
    public void establecerValor(String valor){
        this.cadena = valor;
    }
    public void establecerValor(LocalDateTime valor){
        this.fecha = valor;
    }
    
    public String mostrar(){
        return this.entero + " - " + this.cadena + " - " + this.fecha.toString();
    }
    
    public static String mostrar (Cosa obj){
        return obj.mostrar();

    }
    
}
