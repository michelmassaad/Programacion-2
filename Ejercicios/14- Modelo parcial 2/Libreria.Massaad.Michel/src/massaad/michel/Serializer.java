/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package massaad.michel;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author miche
 * @param <T>
 */
public interface Serializer<T> {
    
    boolean writeBinary(String ruta,ArrayList<T> lista);
    List<Book> readBinary(String ruta);
    boolean writeJSON(String ruta ,ArrayList<T> lista);
    List<Book> readJSON(String ruta);
    
    
    
}
