/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package massaad.michel;

import java.io.Serializable;

/**
 *
 * @author miche
 */
public class Producto implements Comparable<Producto>, Serializable{
    public String nombre;
    public String codigoBarra;
    public Categoria categoria;
    public double precio;
    
    public Producto(String nombre, String codigoBarra, Categoria categoria, double precio){
        this.nombre = nombre;
        this.codigoBarra = codigoBarra;
        this.categoria = categoria;
        this.precio = precio;
    }
    
    @Override
    public String toString(){
        return this.nombre + " " + this.codigoBarra + " " + this.categoria + " " + this.precio;
    }
    
    @Override
    public int compareTo(Producto producto) {
        return this.nombre.compareTo(producto.nombre);
    }
    
}
