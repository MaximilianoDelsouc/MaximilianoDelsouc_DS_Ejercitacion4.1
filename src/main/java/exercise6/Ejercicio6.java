package exercise6;

public class Ejercicio6 {
    public static void ejecutar() {        
        Mercado mercado = new Mercado("ACME", 100.0);
        mercado.suscribir(c -> System.out.println("Grafico: " + c));
        mercado.suscribir(c -> System.out.println("Tabla: " + c.simbolo() + " $" + c.precio()));
        mercado.suscribir(c -> {
            if (Math.abs(c.variacionPorcentual()) > 5) {
                System.out.println("Alerta volatilidad: " + c.variacionPorcentual() + "%");
            }
        });
        mercado.actualizarPrecio(103.5);
        mercado.actualizarPrecio(98.2);
    }
}
