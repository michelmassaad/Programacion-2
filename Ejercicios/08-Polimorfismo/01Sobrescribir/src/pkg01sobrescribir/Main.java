/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg01sobrescribir;

/**
 *
 * @author miche
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Sobrescrito obj = new Sobrescrito();

        System.out.println(obj.toString());  // Llama explícitamente a toString()
        System.out.println(obj);             // Implicitamente usa toString()
        System.out.println(obj.hashCode());  // Muestra el hashCode sobrescrito

        boolean rta = obj.equals("Este es mi toString sobrescrito!!!"); // Compara con un String
        System.out.println(rta);  // false, ya que no es del mismo tipo

        rta = obj.equals(new Sobrescrito()); // Compara con otro objeto de la misma clase
        System.out.println(rta);  // true, ya que son del mismo tipo
    }
}
