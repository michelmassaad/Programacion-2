package paquete;

import java.util.Random;

public class Estudiante {
    
    private String nombre;
    private String apellido;
    private String legajo;
    private int notaPrimerParcial;
    private int notaSegundoParcial;
    private static Random random;
    
    static{
        random = new Random();
    }
// Constructor
    public Estudiante(String nombre, String apellido, String legajo){
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }
    
// Setters
    public void setNotaPrimerParcial(int nota){
        this.notaPrimerParcial = nota;
    }
    public void setNotaSegundoParcial(int nota){
        this.notaSegundoParcial = nota;
    }

//Metodos 
    private double calcularPromedio(){
        return (notaPrimerParcial + notaSegundoParcial)/2.0;
    }
    
    private int calcularNotaFinal(){
        if (notaPrimerParcial >=4 && notaSegundoParcial >= 4){
            return random.nextInt(5) + 6;
        }else {
            return -1;    
            }
    }
    
    public String mostrar(){
        String mensaje = "Nombre: " + nombre +
                 "\nApellido: " + apellido +
                 "\nLegajo: " + legajo +
                 "\nNota Primer Parcial: " + notaPrimerParcial +
                 "\nNota Segundo Parcial: " + notaSegundoParcial +
                 "\nPromedio: " + calcularPromedio() + "\n";

        int notaFinal = calcularNotaFinal();
        if (notaFinal !=-1){
            mensaje += "\nNota Final: " + notaFinal;
        }else{
            mensaje += "Alumno Desaprobado";
        }
        
        return mensaje;
    }
    
}
