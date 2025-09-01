/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author miche
 */
public class Persona {
    
    public String nombre;
    public LocalDate fechaDeNacimiento;
    public int dni;
    
    public Persona(String nombre,LocalDate fechaDeNacimiento, int dni){
        this.nombre = nombre;        
        this.fechaDeNacimiento = fechaDeNacimiento;
        this.dni = dni;
    }

    Persona() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public int getDni() {
        return dni;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }
    
    private int calcularEdad(){
        LocalDate hoy = LocalDate.now();
        return Period.between(fechaDeNacimiento, hoy).getYears();
    }
    
    public String mostrar(){
        return "Nombre: "+ nombre + 
                "\n DNI: " + dni + 
                "\n Fecha de Nacimiento: " + fechaDeNacimiento +
                "\n Edad: " + calcularEdad();
                
    } 
    
    public String esMayorDeEdad (){
        if (calcularEdad() > 18){
            return "Es mayor de edad";
        }else{
            return "Es menor de edad";
        }
    }
    
    
    
    
}
