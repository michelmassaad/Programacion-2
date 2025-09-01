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
public class ComparadorCodigoBarraProducto implements Comparator<Producto>{

    @Override
    public int compare(Producto producto1, Producto producto2) {
        return producto1.codigoBarra.compareTo(producto2.codigoBarra);
    }

}
