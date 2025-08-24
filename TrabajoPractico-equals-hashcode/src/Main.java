import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Producto> productos = new HashSet<>();

        Producto p1 = new Producto("A1", "Fideos", 250.00);
        Producto p2 = new Producto("A2", "Arroz", 100.00);
        Producto p3 = new Producto("A3", "Fideos", 200.00);
        Producto p4 = new Producto("A1", "Pan", 300.00);
        Producto p5 = new Producto("A4", "Fideos", 250.00);
        Producto p6 = new Producto("A4", "Arroz", 100.00);
        Producto p7 = new Producto("A5", "Fideos", 200.00);
        Producto p8 = new Producto("A6", "Pan", 300.00);


        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        productos.add(p4);
        productos.add(p5);
        productos.add(p6);
        productos.add(p7);
        productos.add(p8);

        System.out.println("Productos en la coleccion: ");
        for (Producto p : productos) {
            System.out.println(p);
        }

    }
}
