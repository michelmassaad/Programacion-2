package avion_volador;


public class main {

    public static void main(String[] args) {
        
        Avion avion = new Avion();
        Helicoptero helicoptero = new Helicoptero();
        
        avion.despegar();
        avion.aterrizar();
        helicoptero.despegar();
        helicoptero.aterrizar();
        
    }
    
}
