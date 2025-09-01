/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package massaad.michel;

import java.util.Comparator;

/**
 *
 * @author miche
 */
public class ComparadorPrecioProducto implements Comparator<Producto>{
    
    @Override
    public int compare(Producto producto1, Producto producto2) {
        return Double.compare(producto1.precio,producto2.precio);
    }

}
