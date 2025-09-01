/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package massaad.michel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/**
 *
 * @author miche
 */
public class Estante implements Iterable<Producto>, Manipulable<Producto>, Serializadora<Producto>{
    public ArrayList<Producto> productos;
    
    public Estante(){
        this.productos = new ArrayList<>();
    }
    
    public void sortProductos(){
        Collections.sort(this.productos);
    }
    
    public void sortProductos(Comparator<Producto> comparador){
        Collections.sort(this.productos, comparador);
    }
    
    
    @Override
    public Iterator<Producto> iterator() {
        return productos.iterator();
    }

    @Override
    public boolean agregar(Producto item) {
        if (item == null) throw new ProductoNuloException("Producto nulo no permitido.");
        return productos.add(item);
    }

    @Override
    public boolean eliminar(Producto item) {
        if (!productos.contains(item)){
            throw new ProductoNoEncontradoException("Producto no encontrado");
        }
        return productos.remove(item);
    }

    @Override
    public ArrayList<Producto> obtenerTodos() {
        if (productos.isEmpty())
            throw new EstanteVacioException("El estante está vacío.");
        return productos;
    }

    @Override
    public List<Producto> filtrar(Predicate<Producto> filtro) {
        List<Producto> listafiltrada = new ArrayList<>();
        for (Producto p : productos) {
            if (filtro.test(p)) {
                listafiltrada.add(p);
            }
        }
        return listafiltrada;
    }

    @Override
    public boolean serializarBinario(String ruta, ArrayList<Producto> productos) {
        // Serialización
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ruta))) {
            out.writeObject(productos);
            System.out.println("Lista serializada: " + productos);
            return true;
        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Producto> deserializarBinario(String ruta) {
    // Deserialización
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ruta))) {

            ArrayList<Producto> listaDeserializada = (ArrayList<Producto>) in.readObject();
            System.out.println("Lista deserializada: " + listaDeserializada);
            return listaDeserializada;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
}
