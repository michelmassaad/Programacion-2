
//package massaad.michel;
//
//import com.google.gson.Gson;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.io.FileReader;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.io.ObjectInputStream;
//import java.io.ObjectOutputStream;
//import java.util.ArrayList;
//import java.util.Arrays;
//
///**
// *
// * @author miche
// */
//public class SerializacionDeserealizacion implements Serializer<Book> {
//    
//    @Override
//    public void writeBinary(ArrayList<Book> libros){    
//        // Serialización
//        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("libros.dat"))) {
//
//            out.writeObject(libros);
//
//            System.out.println("Lista serializada: " + libros);
//
//        } catch (IOException e) {
//            System.out.println("ERROR: " + e.getMessage());
//        }
//    }
//    
//    @Override
//    public void readBinary(ArrayList<Book> libros){
//        // Deserialización
//        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("libros.dat"))) {
//
//            ArrayList<Book> listaDeserializada = (ArrayList<Book>) in.readObject();
//
//            System.out.println("Lista deserializada: " + listaDeserializada);
//
//        } catch (IOException | ClassNotFoundException e) {
//            System.out.println("ERROR: " + e.getMessage());
//        }
//    }
//
//    @Override
//    public void writeJSON(ArrayList<Book> libros) {
//        // Convertir objeto a JSON
//        Gson gson = new Gson();
//        
//        try(FileWriter write = new FileWriter("libros.json")){
//            gson.toJson(libros,write);
//            System.out.println("Se guardo correctamente");    
//        
//        }catch(Exception e){
//            System.out.println("ERROR: " + e.getMessage());
//        }
//        
//    }
//
//    @Override
//    public void readJSON(ArrayList<Book> libros) {
//        // Convertir JSON a objeto
//        Gson gson = new Gson();
//        
//        try(FileReader reader = new FileReader("libros.json")){
//            Book[] librosArray = gson.fromJson(reader, Book[].class);
//            ArrayList<Book> listaDesdeJson = new ArrayList<>(Arrays.asList(librosArray));
//            System.out.println("Objeto desde JSON: " + listaDesdeJson);
//        }catch(Exception e){
//            System.out.println("ERROR: " + e.getMessage());
//        }
//    }
//    
//}
