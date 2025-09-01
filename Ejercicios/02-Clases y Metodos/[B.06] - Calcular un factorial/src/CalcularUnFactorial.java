
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
El factorial de un número es una operación que consiste en multiplicar un número “n” por todos los números
enteros positivos que estén debajo de él, por ejemplo el factorial de 3 es el resultado de multiplicar 3 por 2 por 1.
En una aplicación de consola, desarrollar un método estático que calcule el factorial de un número dado.
 */
public class CalcularUnFactorial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = input.nextInt();

        long resultado = Factorial.calcularFactorial(numero);

        System.out.println("El factorial de " + numero + " es: " + resultado);

        input.close();
    }
    
}
