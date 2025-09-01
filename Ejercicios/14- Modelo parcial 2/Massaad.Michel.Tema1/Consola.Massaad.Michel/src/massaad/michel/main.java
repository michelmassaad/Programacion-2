package massaad.michel;

import java.util.List;

public class main {

    public static void main(String[] args) {
        // TODO code application logic here
        Estante estante = new Estante();
        estante.agregar(new Producto("Laptop", "123ABC", Categoria.ELECTRONICA, 150000));
        estante.agregar(new Producto("Silla", "456DAS", Categoria.HOGAR, 30000));
        estante.agregar(new Producto("Camisa", "789DFS", Categoria.MODA, 9000));
        estante.agregar(new Producto("Perfume", "101HFD", Categoria.BELLEZA, 5000));
        estante.agregar(new Producto("TELEFONO", "432FDH", Categoria.ELECTRONICA, 80000));
        
         // Intentar agregar producto nulo
        try {
            estante.agregar(null);
        } catch (ProductoNuloException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        
        //orden natural
        estante.sortProductos();
        System.out.println("\nOrden natural:");
        for (Producto p : estante) System.out.println(p);
        
        // Orden por código
        estante.sortProductos(new ComparadorCodigoBarraProducto());
        System.out.println("\nOrden por codigo:");
        for (Producto p : estante) System.out.println(p);

        // Orden por precio
        estante.sortProductos(new ComparadorPrecioProducto());
        System.out.println("\nOrden por precio:");
        for (Producto p : estante) System.out.println(p);

        // Orden por categoría
        estante.sortProductos(new ComparadorCategoriaProducto());
        System.out.println("\nOrden por categoria:");
        for (Producto p : estante) System.out.println(p);
        
        // Filtrar por categoría
        System.out.println("\nFiltrar por ELECTRONICA y HOGAR:");
        List<Producto> filtrados = estante.filtrar(p -> 
            p.categoria == Categoria.ELECTRONICA || p.categoria == Categoria.HOGAR
        );
        for (Producto p : filtrados) System.out.println(p);
        
        // Eliminar producto inexistente
        try {
            estante.eliminar(new Producto("Producto no existente", "455sad", Categoria.HOGAR, 0));
        } catch (ProductoNoEncontradoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        
        // Intentar obtener de estante vacío
        try {
            Estante estanteNulo = new Estante();
            estanteNulo.obtenerTodos();
        } catch (EstanteVacioException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        
//         Eliminar un producto
        try {
            estante.eliminar(new Producto("Perfume", "101HFD", Categoria.BELLEZA, 5000));
            System.out.println("\nEstante después de eliminar Perfume:");
            for (Producto p : estante) System.out.println(p);
    
        } catch (ProductoNoEncontradoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // SERIALIZAR BINARIO
        if (estante.serializarBinario("productos.dat", estante.obtenerTodos())) {
            System.out.println("Se serializó en binario");
        }
        else{
            System.out.println("NO se serializó a binario");
        }
        
        //DESERIALIZAR BINARIO
        List<Producto> deserializados = estante.deserializarBinario("productos.dat");
        System.out.println("\nProductos deserializados:");
        for (Producto p : deserializados) System.out.println(p);
        
    }
    
}
