/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author miche
 */
public class Conversora {

    // Método que convierte de decimal a binario
    public static String decimalBinario(double numeroDecimal) {
        int entero = (int) numeroDecimal; // Nos quedamos con la parte entera
        return Integer.toBinaryString(entero);
    }

    // Método que convierte de binario a decimal
    public static double binarioDecimal(String numeroBinario) {
        int decimal = Integer.parseInt(numeroBinario, 2); // Parseamos de base 2
        return (double) decimal;
    }

}
