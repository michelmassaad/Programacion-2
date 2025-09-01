package tintaytempera;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Paleta {

    private Tempera[] colores;
    private int cantidadMaximaColores;

    public Paleta(int int1) {
        // Constructor a resolver...
        this.cantidadMaximaColores = int1;
        this.colores = new Tempera[cantidadMaximaColores];
    }
    
    public String mostrar() {
        String resultado = "Paleta:\n";
        for (int i = 0; i < this.cantidadMaximaColores; i++) {
            if (this.colores[i] != null) {
                resultado += Tempera.mostrar(this.colores[i]) + "\n";
            }
        }
        return resultado;
    }

    private int obtenerIndice() {
       for (int i = 0; i < colores.length; i++) {
           if (colores[i] == null)
               return i;
       }
       return -1;
   }

    private int obtenerIndice(Tempera t) {
       for (int i = 0; i < colores.length; i++) {
           if (colores[i] != null && Tempera.sonIguales(colores[i], t))
               return i;
       }
       return -1;
   }

    public static boolean sonIguales(Paleta paleta, Tempera tempera) {
        return paleta.obtenerIndice(tempera) != -1;
    }

    public static boolean sonDistintos(Paleta paleta, Tempera tempera) {
        return !sonIguales(paleta,tempera);
    }

    public static Paleta add(Paleta paleta, Tempera tempera) {
        int idx = paleta.obtenerIndice(tempera);
        if (idx != -1) {
            Tempera.add(paleta.colores[idx], 1);
        } else {
            int libre = paleta.obtenerIndice();
            if (libre != -1)
                paleta.colores[libre] = tempera;
        }
        return paleta;
    }

    public static Paleta add(Paleta paleta1, Paleta paleta2) {
        // Método a resolver...
        Paleta nueva = new Paleta(paleta1.cantidadMaximaColores + paleta2.cantidadMaximaColores);
        for (Tempera t : paleta1.colores){
            if (t != null)
                add(nueva,t);
        }
        for (Tempera t : paleta2.colores){
            if (t != null)
                add(nueva,t);
        }
        
        return nueva;
    }

    public static Paleta remove(Paleta paleta, Tempera tempera) {
        int i = paleta.obtenerIndice(tempera);
        if (i != -1){
            int nuevaCantidad = paleta.colores[i].getCantidad() - 1;
            paleta.colores[i].setCantidad(nuevaCantidad);
            if (nuevaCantidad <= 0){
                paleta.colores[i] = null;
            }
        }
        return paleta;
    }
    
//    public static Paleta remove(Paleta paleta, Tempera tempera) {
//        int i = paleta.obtenerIndice(tempera);
//        if (i != -1){
//            paleta.colores[i].cantidad--;
//
//            if (paleta.colores[i].cantidad <= 0){
//                paleta.colores[i] = null;
//            }
//        }
//        return paleta;
//    }


}