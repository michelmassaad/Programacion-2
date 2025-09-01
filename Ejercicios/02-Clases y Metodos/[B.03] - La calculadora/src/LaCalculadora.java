
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
[B.03] - La calculadora
Realizar un programa que permita realizar operaciones matemáticas simples (suma, resta, multiplicación y división).
Crear una clase llamada Calculadora que posea dos métodos estáticos (de clase):
calcular (público): Recibirá tres parámetros, el primer parámetro será el primer operando, el segundo parámetro
será el segundo operando y el tercer y último parámetro será la operación matemática a realizar. El método
devolverá el resultado de dicha operación.
validar (privado): Recibirá como parámetro al segundo operando de la función calcular. Este método se debe utilizar
sólo cuando la operación elegida sea la DIVISIÓN. Este método devolverá true si el operando es distinto de cero,
false caso contrario.
Se le debe pedir al usuario que ingrese dos números y la operación que desea realizar (ingresando el caracter +, -, *,
o /).
El usuario decidirá cuándo finalizar el programa.
 */
public class LaCalculadora {
    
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

public static double calcular(double operando, double operando2, String operacion){
    switch (operacion) {
        case "+":
            return (operando + operando2);
        case "-":
            return (operando - operando2);
        case "*":
            return (operando * operando2);
        case "/":
            if(validar(operando2)){
                return (operando / operando2);
            } else{
                System.out.println("No se puede dividir por cero.");
                return Double.NaN;
            }
        default:
            System.out.println("No ingreso una operacion correcta.");
            return Double.NaN;
    }
}
    
private static boolean validar(double operando2){
    return operando2 !=0 ; 
}
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        boolean seguir = true;

        System.out.println("Calculadora(suma, resta, multiplicacion, division) ");

        
        while(seguir){
            System.out.print("Ingrese un numero : ");
            double numero1 = input.nextDouble();

            System.out.print("Ingrese otro numero : ");
            double numero2 = input.nextDouble();
            
            input.nextLine();
            System.out.print("Ingrese que operacion desea realizar(+,-,*,/) : ");
            String operacion = input.nextLine();

            double resultado = calcular(numero1, numero2, operacion);
            
            if (!Double.isNaN(resultado)){
                System.out.println("Resultado: " + resultado);
            }
        
            seguir = validarS_N();
        }

    System.out.println("Programa finalizado");
    input.close();
    
    }
}
