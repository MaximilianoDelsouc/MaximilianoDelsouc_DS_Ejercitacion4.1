package exercise4;

public class Ejercicio4 {
    public static void ejecutar() {        
        Producto producto = new Producto("Auriculares", 12, 5);
        producto.registrar((nombre, cantidad) ->
            System.out.println("Compras: reabastecer " + nombre + " (queda " + cantidad + ")"));
        producto.registrar((nombre, cantidad) ->
            System.out.println("Marketing: activar liquidacion para " + nombre));
        producto.vender(6);
        producto.vender(2);
    }
}
