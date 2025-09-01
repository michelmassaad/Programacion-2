/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
[B.01] - Validador de rangos
Realizar una clase llamada Validadora que posea un método estático llamado validar con la siguiente firma:
boolean validar(int valor, int min, int max)
● valor: dato a validar.
● min: mínimo valor incluido.
● max: máximo valor incluido.
Pedir al usuario que ingrese 10 números enteros. Validar con el método desarrollado anteriormente que estén
dentro del rango -100 y 100.
Terminado el ingreso mostrar el valor mínimo ingresado, valor máximo ingresado y el promedio.
IMPORTANTE
Utilizar variables escalares.
 */
import java.util.Scanner;

public class Validadora {

    // Método estático para validar el rango
    public static boolean validar(int valor, int min, int max) {
        return valor >= min && valor <= max;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int TOTAL_NUMEROS = 10;
        final int MIN_RANGO = -100;
        final int MAX_RANGO = 100;

        int numero;
        int suma = 0;
        int minimo = Integer.MAX_VALUE;
        int maximo = Integer.MIN_VALUE;

        for (int i = 0; i < TOTAL_NUMEROS; i++) {
            System.out.print("Ingrese un número entre " + MIN_RANGO + " y " + MAX_RANGO + ": ");
            numero = input.nextInt();

            while (!validar(numero, MIN_RANGO, MAX_RANGO)) {
                System.out.print("Número fuera de rango. Reingrese: ");
                numero = input.nextInt();
            }

            suma += numero;

            if (numero < minimo){ 
                minimo = numero;
            }
            if (numero > maximo){
                maximo = numero;
            }
        }

        double promedio = suma / TOTAL_NUMEROS;

        System.out.println("\nRESULTADOS:");
        System.out.println("Mínimo ingresado: " + minimo);
        System.out.println("Máximo ingresado: " + maximo);
        System.out.println("Promedio: " + promedio);

        input.close();
    }
}
