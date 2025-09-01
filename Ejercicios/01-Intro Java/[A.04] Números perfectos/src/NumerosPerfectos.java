
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author miche
    [A.04] Números perfectos
   Un número perfecto es un entero positivo, que es igual a la suma de todos los enteros positivos
   (excluido 3 el mismo) que son divisores del número.
   El primer número perfecto es 6, ya que los divisores de 6 son 1, 2 y 3; y 1 + 2 + 3 = 6.
   Escribir una aplicación que encuentre los 4 primeros números perfectos.
 */
public class NumerosPerfectos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        final int MAX_NUM_PER = 4;
        int encontrados = 0;
        int numero = 2;

        System.out.println("Los primeros " + MAX_NUM_PER + " numeros perfectos son:");

        while (encontrados < MAX_NUM_PER) {
            int sumaDivisores = 0;

            // Sumar los divisores propios de 'numero'
            for (int i = 1; i <= numero / 2; i++) {
                if (numero % i == 0) {
                    sumaDivisores += i;
                }
            }

            // Verificar si el número es perfecto
            if (sumaDivisores == numero) {
                System.out.println(numero);
                encontrados++;
            }

            numero++;
        }
    }
    
}
