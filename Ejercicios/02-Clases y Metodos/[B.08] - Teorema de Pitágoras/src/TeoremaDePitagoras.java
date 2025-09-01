
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
[B.08] - Pitágoras estaría orgulloso
Crear una aplicación de consola que pida al usuario ingresar la base y la altura de un triángulo en centímetros.
El programa deberá calcular la longitud de la hipotenusa aplicando el teorema de pitágoras y usar los métodos pow
y sqrt de la clase Math para realizar los cálculos.
Mostrar el resultado en la consola.
 */
public class TeoremaDePitagoras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese la base del triángulo (cm): ");
        double base = input.nextDouble();

        System.out.print("Ingrese la altura del triángulo (cm): ");
        double altura = input.nextDouble();

        // Usamos Math.pow(base, 2) para elevar al cuadrado y Math.sqrt() para raíz cuadrada
        double hipotenusa = Math.sqrt(Math.pow(base, 2) + Math.pow(altura, 2));

        System.out.printf("La longitud de la hipotenusa es: %.2f cm\n", hipotenusa);

        input.close();
    }
    
}
