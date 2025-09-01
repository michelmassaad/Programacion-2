package filtrado;

public class Producto {
    
    public String nombre;
    public String categoria;
    public double precio;
    public String fechaCaducidad;
    
    public Producto(String nombre, String categoria, double precio, String fechaCaducidad) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.fechaCaducidad = fechaCaducidad;
    }
    
    @Override
    public String toString() {
        return "Producto {" +
               "Nombre: '" + nombre + '\'' +
               ", Categoría: '" + categoria + '\'' +
               ", Precio: $" + precio +
               ", Fecha de Caducidad: " + fechaCaducidad +
               '}';
    }
}
