package ejercicio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Usuario {

    public String nombre;
    public int edad;
    
    public Usuario(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public Usuario(){
        this.nombre = "";
        this.edad = 0;
    }
    
    @Override
    public String toString() {
        return "Nombre: " + this.nombre + "\nEdad: " + this.edad;
    }
    
    public static boolean ingresarDatos(Usuario usuario){
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.println("Ingrese el nombre: ");
            usuario.nombre = (scanner.nextLine());
            
            System.out.println("Ingrese la edad:");
            usuario.edad = Integer.parseInt(scanner.nextLine());
            
            return true;
        } catch (Exception e) {
            System.out.println("Error al ingresar los datos: " + e.getMessage());
            return false;
        }
    }
    
    public static Usuario recuperarDatos(String ruta) {
        try(BufferedReader lector = new BufferedReader(new FileReader(ruta))){
            String linea;
            if((linea = lector.readLine()) != null){
                String [] partes = linea.split(";");
                if (partes.length == 3){
                    String nombre = partes[0];
                    int edad = Integer.parseInt(partes[1]);
                    return new Usuario(nombre,edad);
                }
            }
        }catch(IOException e){
            System.out.println("Ocurrio un error al leer el archivo:"+ e.getMessage());
        }
        
        return null;
    }
    
    public static ArrayList<Usuario> recuperarDatos(String ruta, ArrayList<Usuario> listaUsuarios){
        try(BufferedReader lector = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = lector.readLine()) != null){
                String [] partes = linea.split(";");
                if (partes.length == 3){
                    String nombre = partes[0];
                    int edad = Integer.parseInt(partes[1]);
                    Usuario user = new Usuario(nombre,edad);
                    listaUsuarios.add(user);
                }

            }
        }catch(IOException e){
            System.out.println("Ocurrio un error al leer el archivo:"+ e.getMessage());
        }
        return listaUsuarios;
    }
    
    public static void main(String[] args) {
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Cuantos usuarios desea ingresar?");
        int cantidad = 0;
        cantidad = Integer.parseInt(scanner.nextLine());
        
        
        for (int i = 0; i <cantidad; i++) {
            System.out.println("ingreso usuario"+ i+1+ ":");
            Usuario user = new Usuario();
            
            while (!ingresarDatos(user)) {
            System.out.println("Por favor, vuelva a ingresar los datos correctamente.");
            }
            listaUsuarios.add(user);
        }
        
        // 4. Mostrar datos ingresados
        System.out.println("\nDatos del usuario:");
//        System.out.println(user1);
        
        String rutaRelativa = "src/ejercicio";
        File carpeta = new File(rutaRelativa);
        
        LocalDateTime fechaActual = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaFormateada = fechaActual.format(formato);
        
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        
        File archivo = new File(carpeta, "usuario.txt");

        try (FileWriter fw = new FileWriter(archivo,true)) {
            for (Usuario lista : listaUsuarios) {
                fw.write(lista.nombre + ";" + lista.edad + ";" + fechaFormateada + "\n");
            }
            
            System.out.println("Datos guardados correctamente.");
        } catch (IOException e) {
            System.out.println("No se pudo escribir: " + e.getMessage());
        }
        
        //
//        Usuario userRecuperado = recuperarDatos(archivo.getAbsolutePath());
//        System.out.println(userRecuperado);
        
        //8
        ArrayList<Usuario> listaUsuariosRecuperados = new ArrayList<>();
        listaUsuariosRecuperados = recuperarDatos(archivo.getAbsolutePath(), listaUsuariosRecuperados);
        System.out.println(listaUsuariosRecuperados);
        
    }
    
}
