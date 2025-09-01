
package massaad.michel;

import com.google.gson.Gson;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;


public class Library implements Iterable<Book>,Repository<Book>,Serializer<Book>{
    
    public ArrayList<Book> books;
    
    public Library(){
        this.books = new ArrayList<>();
    }
    
    public void sortBooks(){
        Collections.sort(this.books);
    }
    
    public void sortBooks(Comparator<Book> comparador){
        Collections.sort(this.books, comparador);
    }

    @Override
    public Iterator<Book> iterator() {
        return books.iterator();
    }
    
    @Override
    public void add(Book book) {
        books.add(book);
    }

    @Override
    public void remove(Book book) {
        books.remove(book);
    }
    
    @Override
    public ArrayList<Book> getAll() {
        return books;
    }

    @Override
    public boolean writeBinary(String ruta ,ArrayList<Book> libros) {
        // Serialización
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ruta))) {
            out.writeObject(libros);
            System.out.println("Lista serializada: " + libros);
            return true;
        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Book> readBinary(String ruta) {
        // Deserialización
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ruta))) {

            ArrayList<Book> listaDeserializada = (ArrayList<Book>) in.readObject();
            System.out.println("Lista deserializada: " + listaDeserializada);
            return listaDeserializada;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public boolean writeJSON(String ruta ,ArrayList<Book> libros) {
         // Convertir objeto a JSON
        Gson gson = new Gson();
        
        try(FileWriter write = new FileWriter("libros.json")){
            gson.toJson(libros,write);
            System.out.println("Se guardo correctamente");
            return true;
        
        }catch(Exception e){
            System.out.println("ERROR: " + e.getMessage());
            return false;
        }
        
    }

    @Override
    public List<Book> readJSON(String ruta) {
        // Convertir JSON a objeto
        Gson gson = new Gson();
        
        try(FileReader reader = new FileReader(ruta)){
            Book[] librosArray = gson.fromJson(reader, Book[].class);
            ArrayList<Book> listaDesdeJson = new ArrayList<>(Arrays.asList(librosArray));
            System.out.println("Objeto desde JSON: " + listaDesdeJson);
            return listaDesdeJson;
        }catch(Exception e){
            System.out.println("ERROR: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}