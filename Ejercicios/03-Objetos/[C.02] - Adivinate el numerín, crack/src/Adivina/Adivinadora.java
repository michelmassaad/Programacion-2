/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Adivina;

import java.util.Random;

/**
 *
 * @author miche
 */
public class Adivinadora {
    public int numeroSecreto;
    public int intentos;
    
    
    public Adivinadora(){
        Random numero = new Random();
        this.numeroSecreto = numero.nextInt(10);
        this.intentos = 0;
    }
    
    public String adivinar(int numero){
//        this.intentos +=1;
        String resultado;
        if (numero > this.numeroSecreto){
            resultado = "Mayor";
            this.intentos += 1;
        }
        else if (numero < this.numeroSecreto){
            resultado = "Menor";
            this.intentos +=1;
        }else{
            resultado = "Igual";
            this.intentos +=1;
        }
        return resultado;
    }
    
    
    
}
