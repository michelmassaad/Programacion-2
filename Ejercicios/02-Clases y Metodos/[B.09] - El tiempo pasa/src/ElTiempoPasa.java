/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
[B.09] - El tiempo pasa...
Crear un método estático que reciba una fecha y calcule el número de días que pasaron desde esa fecha hasta la
fecha actual. Tener en cuenta los años bisiestos.
Pedir por consola la fecha de nacimiento de una persona (día, mes y año) y calcule el número de días vividos por
esa persona hasta la fecha actual utilizando el método desarrollado anteriormente.
Ayudarse con las funcionalidades del tipo LocalDateTime para resolver el ejercicio.
 */
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class ElTiempoPasa {

    // Método que calcula los días entre una fecha dada y hoy
    public static long calcularDiasVividos(LocalDate fechaNacimiento) {
        LocalDate fechaActual = LocalDate.now(); // Fecha de hoy
        return ChronoUnit.DAYS.between(fechaNacimiento, fechaActual); // Diferencia en días
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el día de nacimiento: ");
        int dia = input.nextInt();

        System.out.print("Ingrese el mes de nacimiento: ");
        int mes = input.nextInt();

        System.out.print("Ingrese el año de nacimiento: ");
        int anio = input.nextInt();

        // Crear el objeto LocalDate con la fecha ingresada
        LocalDate fechaNacimiento = LocalDate.of(anio, mes, dia);

        // Calcular días vividos
        long diasVividos = calcularDiasVividos(fechaNacimiento);

        System.out.println("Has vivido aproximadamente " + diasVividos + " días.");

        input.close();
    }
}

