package massaad.michel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        // Método a resolver...
        Barco crucero = new Crucero(3, "Brasil");
        Barco transatlantico = new Transatlantico(3, "Australia");

        Pasajero p1 = new Pasajero("Fernandez", "Lucia", Rangos.CLIENTE);
        Pasajero p2 = new Pasajero("Perez", "Carlos", Rangos.CAMARERO);
        Pasajero p3 = new Pasajero("Garcia", "Ana", Rangos.COCINERO);
    
        crucero.ingresar(p1);
        crucero.ingresar(p2);
        crucero.ingresar(p3);
   
        Pasajero p4 = new Pasajero("Lopez", "Juan", Rangos.CLIENTE);
        Pasajero p5 = new Pasajero("Diaz", "Sofia", Rangos.CAMARERO);
        Pasajero p6 = new Pasajero("Mendez", "Lucas", Rangos.CAPITAN);
        Pasajero p7 = new Pasajero("Ruiz", "Carla", Rangos.COCINERO);

        transatlantico.ingresar(p4);
        transatlantico.ingresar(p5);
        transatlantico.ingresar(p6);
        transatlantico.ingresar(p7); // ESTE NO DEBERIA ENTRAR
        
        System.out.println("\n Info Crucero");
        System.out.println(crucero);
        System.out.println("\n Info transatlantico");
        System.out.println(transatlantico);

    }

}