/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg01sobrescribir;

/**
 *
 * @author miche
 */
public class Sobrescrito {
    
    @Override 
    public String toString(){
        return "Este es mi toString sobrescrito!!";
    }
 
    @Override
    public boolean equals(Object obj){
        return obj instanceof Sobrescrito;
    }

    @Override
    public int hashCode() {
        return 42014133;
    }
    
}
