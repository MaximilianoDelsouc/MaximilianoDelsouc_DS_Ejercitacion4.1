package exercise2;

public class Ejercicio2 {
    public static void ejecutar() {    
        Reproductor reproductor = new Reproductor();
        reproductor.registrar((estado, titulo) -> System.out.println("Barra inferior -> " + estado + ": " + titulo));
        reproductor.registrar((estado, titulo) -> System.out.println("Miniatura -> " + estado + ": " + titulo));
        reproductor.registrar((estado, titulo) -> System.out.println("Widget principal -> " + estado + ": " + titulo));
        reproductor.cambiarEstado("REPRODUCIENDO", "Cancion de ejemplo");
        reproductor.cambiarEstado("PAUSADO", "Cancion de ejemplo");
    }
}
