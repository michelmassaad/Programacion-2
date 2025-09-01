
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author miche
 * 
 * [A.02] Potencias
    Ingresar un número y mostrar: el cuadrado y el cubo del mismo.
    Se debe validar que el número sea mayor que cero, caso contrario, mostrar el mensaje:
    "ERROR.
    ¡Reingresar número!".
 */
public class Potencias {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int numero;
        
        do{
        System.out.print("Ingresa un numero: ");
        numero = input.nextInt();
        
        if (numero < 0){
            System.out.println("ERROR.¡Reingresar número!");
        }
        } while(numero < 0);
        
        double cuadrado = Math.pow(numero, 2); // Usa el metodo Math.pow()
        double cubo = Math.pow(numero, 3);
        
        System.out.println("El cuadrado de "+ numero +": " + cuadrado);
        System.out.println("El cubo de "+ numero +": " + cubo);

        
        input.close();
    
    }
    
}
