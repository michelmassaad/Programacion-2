package calculadora;

import static calculadora.CalculadoraDeAreas.*;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
Realizar una clase llamada CalculadoraDeArea que posea tres métodos de clase (estáticos) que realicen el cálculo
del área que corresponda:
● public static double calcularAreaCuadrado(double longitudLado)
● public static double calcularAreaTriangulo(double base, double altura)
● public static double calcularAreaCirculo(double radio)
El ingreso de los datos como la visualización se deberán realizar desde el método main().
 */
public class Calculadora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Área de un Cuadrado
        System.out.print("Ingrese la longitud del lado del cuadrado: ");
        double lado = input.nextDouble();
        System.out.println("Área del cuadrado: " + calcularAreaCuadrado(lado));

        // Área de un Triángulo
        System.out.print("\nIngrese la base del triángulo: ");
        double base = input.nextDouble();
        System.out.print("Ingrese la altura del triángulo: ");
        double altura = input.nextDouble();
        System.out.println("Área del triángulo: " + calcularAreaTriangulo(base, altura));

        // Área de un Círculo
        System.out.print("\nIngrese el radio del círculo: ");
        double radio = input.nextDouble();
        System.out.println("Área del círculo: " + calcularAreaCirculo(radio));

        input.close();
    }
    
}
