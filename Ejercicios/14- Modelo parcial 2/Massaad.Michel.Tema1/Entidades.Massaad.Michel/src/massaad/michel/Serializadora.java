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
public interface Serializadora<T> {
    boolean serializarBinario(String ruta,ArrayList<T> lista);
    List<T> deserializarBinario(String ruta);
}
