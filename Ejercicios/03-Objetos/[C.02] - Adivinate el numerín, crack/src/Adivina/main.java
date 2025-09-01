package Adivina;
/**
 *
 * @author miche
 */
import java.util.Scanner;

public class main {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner ingreso = new Scanner(System.in);
        int numero;
        String resultado;
        
        Adivinadora juego = new Adivinadora();
              
        do{
            System.out.println("Intento"+ juego.intentos);
            System.out.println("Ingrese un numero del 1 al 10");
            numero = ingreso.nextInt();
            resultado = juego.adivinar(numero);
            System.out.println("numero ingresado");
            System.out.println(resultado);
            
        }while(!resultado.equals("Igual"));
        
        System.out.println("ganaste");
        
    }
    
}
