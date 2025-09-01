package tintaytempera;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Tempera tempera1 = new Tempera(Color.ROJO, "Faber", 5);
        Tempera tempera2 = new Tempera(Color.ROJO, "Faber", 3);
        Paleta paleta = new Paleta(5);

        Paleta.add(paleta, tempera1);
        Paleta.add(paleta, tempera2);  // se suma cantidad porque son iguales

        System.out.println(paleta.mostrar());  // muestra la paleta
    }
}
