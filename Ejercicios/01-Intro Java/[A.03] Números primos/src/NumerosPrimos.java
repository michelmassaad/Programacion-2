
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author miche
    Mostrar por pantalla todos los números primos que haya hasta el número que ingrese el usuario por
    2 consola.
    Nota: Utilizar estructuras repetitivas, selectivas y la función módulo (%).
 */
public class NumerosPrimos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Ingrese un número entero positivo: ");
        int numeroIngresado = input.nextInt();
        
        System.out.println("Los numeros primos hasta el "+ numeroIngresado + ": ");
                
        for (int i = 2; i <= numeroIngresado; i++){
            boolean esPrimo = true;

            // Verificamos si 'i' es divisible por algún número entre 2 y i-1
            for (int j = 2; j < i; j++) {
                if (i % j == 0) { // <--- USO DE MODULO %
                    esPrimo = false;
                    break;
                }
            }
            //Resultados
            if (esPrimo) {
                System.out.print(i + " ");
            }
        }

        input.close();
        
        
    }
    
}
