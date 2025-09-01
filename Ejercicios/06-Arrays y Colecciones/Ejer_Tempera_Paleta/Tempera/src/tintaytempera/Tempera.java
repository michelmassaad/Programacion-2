package tintaytempera;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Tempera {

    private Color color;
    private String marca;
    private int cantidad;

    public Tempera(Color color, String marca, int cantidad) {
        // Constructor a resolver...
        this.color = color;
        this.marca= marca;
        this.cantidad = cantidad;
    }

    private String mostrar() {
        return "Color: " + this.color + ", Marca: " + this.marca + ", Cantidad: " + this.cantidad;
    }

    public int getCantidad() {
        // Método a resolver...
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
        
    public static String mostrar(Tempera tempera) {
        return tempera.mostrar(); 
    }

    public static boolean sonIguales(Tempera tempera1, Tempera tempera2) {
                   
        return tempera1.color == tempera2.color && tempera1.marca.equals(tempera2.marca);
    }

    public static boolean sonDistintos(Tempera tempera1, Tempera tempera2) {
        // Método a resolver...
        return ! (Tempera.sonIguales(tempera1, tempera2));
    }

    public static Tempera add(Tempera tempera1, double cantidad) {
        // Método a resolver...
        tempera1.cantidad += cantidad ;
        return tempera1;
    }

}