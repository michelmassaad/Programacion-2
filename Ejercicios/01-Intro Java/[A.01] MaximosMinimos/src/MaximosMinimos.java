
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author miche
 * [A.01] Máximos, mínimos y promedios
Ingresar 5 números por consola, guardandolos en una variable escalar.
Calcular y mostrar: el valor máximo, el valor mínimo y el promedio.
 */
public class MaximosMinimos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int numMax = Integer.MIN_VALUE; // valor más pequeño posible;

        for (int i=0; i<5; i ++){    
               System.out.print("Ingresa un numero: ");
               int numero = input.nextInt();
//               System.out.println("Numero ingresado:"+ numero);
               if (numero > numMax){
                   numMax = numero;
               }
           }
        System.out.println("Numero Max: "+ numMax);

        input.close();
    }
}

