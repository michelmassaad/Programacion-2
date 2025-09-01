/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
Desarrollar una clase llamada Conversora, que posea dos métodos de clase (estáticos):
● String decimalBinario(double). Convierte un número de decimal a binario.
● double binarioDecimal(String). Convierte un número binario a decimal.
 */
public class ConversorNumerico {

    
    public static void main(String[] args) {
        System.out.println(Conversora.decimalBinario(10)); // Imprime: 1010
        System.out.println(Conversora.binarioDecimal("1010")); // Imprime: 10.0
    }
}
