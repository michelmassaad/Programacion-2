
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
[B.02] - Validadora
Realizar un programa que sume números enteros hasta que el usuario lo determine, por medio de un mensaje
“¿Continua? (S/N)”.
En el método estático validarS_N() de la clase ValidarRespuesta, se validará el ingreso de opciones.
El método NO recibe parámetros y devuelve un valor de tipo booleano, true si se ingresó una “S” y false si se
ingresó una “N”.
El método deberá validar si otro caracter fue ingresado mostrando un mensaje de error y pidiendo el reingreso del
mismo.
 */
public class Validadora {

    // Método estático para validar el rango
    public static boolean validarS_N() {
        Scanner input = new Scanner(System.in);
        String respuesta;
        
        while (true) {
            System.out.println("¿Continua? (S/N): ");
            respuesta = input.nextLine();
    
        if (respuesta.equals("S")) {
                return true;
            } else if (respuesta.equals("N")) {
                return false;
            } else {
                System.out.println("ERROR: Ingrese solo 'S' o 'N'");
            }
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        int suma = 0;
        boolean seguir = true;
        
        while(seguir){
            System.out.print("Ingrese un numero entero : ");
            int numero = input.nextInt();
            suma += numero;
            seguir = validarS_N();
        }
        
        System.out.println("La suma total es: " + suma);
        input.close();
    }
}
