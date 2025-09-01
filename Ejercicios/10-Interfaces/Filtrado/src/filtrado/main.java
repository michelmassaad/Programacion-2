package filtrado;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class main {

    public static void main(String[] args) {
                

        List<Producto> productos = Arrays.asList(
            new Producto("Premium Cafe", "Bebidas", 1500, "2025-06-20"),   // ✅
            new Producto("Chocolates", "Dulces", 800, "2025-07-01"),        // ❌
            new Producto("Premium Chocolare", "Dulces", 1100, "2025-06-25"),     // ✅
            new Producto("Leche", "Lácteos", 900, "2025-06-08")            // ❌
        );
//        Predicate<Producto> filtro1 = producto -> 
//                ((Producto) producto).precio > 1000 && ((Producto) producto).nombre.contains("Premiun");
//        
//        Predicate<Producto> filtro2 = producto -> {
//            try {
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//                LocalDate fechaCaducidad = LocalDate.parse(producto.fechaCaducidad, formatter);
//                LocalDate hoy = LocalDate.now();
//                LocalDate max = hoy.plusDays(30);
//
//                return !fechaCaducidad.isBefore(hoy) && !fechaCaducidad.isAfter(max);
//            } catch (Exception e) {
//                System.out.println("Error con la fecha del producto: " + producto.nombre);
//                return false;
//            }
//        };
//        
//        
//        List<Producto> filtrados = productos.stream()
//            .filter(producto -> filtro1.filtrar(producto) && filtro2.filtrar(producto))
//            .sorted(Comparator.comparingDouble(producto -> producto.precio)) // Ordenar por precio
//            .collect(Collectors.toList());


        FiltroProducto filtroCombinado = p -> {
            boolean cond1 = p.precio > 1000 && p.nombre.contains("Premium");
            LocalDate hoy = LocalDate.now();
            LocalDate caducidad = LocalDate.parse(p.fechaCaducidad, DateTimeFormatter.ISO_LOCAL_DATE);
            long dias = ChronoUnit.DAYS.between(hoy, caducidad);
            boolean cond2 = dias >= 0 && dias <= 30;
            return cond1 && cond2;
        };

        List<Producto> filtrados = new ArrayList<>();
        
        for (Producto p : productos) {
            if (filtroCombinado.filtrar(p)) {
                filtrados.add(p);     
            }
        }
        
        // Mostrar resultados
        System.out.println("Productos filtrados y ordenados:");
        for (Producto p : filtrados) {
            System.out.println(p);
        }
                       
    }
}

