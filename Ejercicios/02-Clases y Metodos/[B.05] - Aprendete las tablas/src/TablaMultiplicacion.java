/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author miche
 */
public class TablaMultiplicacion {

    // Método estático que genera la tabla de multiplicar
    public static String generarTabla(int numero) {
        StringBuilder tabla = new StringBuilder();
        tabla.append("Tabla de multiplicar del número ").append(numero).append(":\n");

        for (int i = 1; i <= 9; i++) {
            tabla.append(String.format("%d x %d = %d\n", numero, i, numero * i));
        }

        return tabla.toString();
}
}