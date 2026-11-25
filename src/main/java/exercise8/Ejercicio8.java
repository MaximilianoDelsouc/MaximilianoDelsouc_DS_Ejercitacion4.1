package exercise8;

public class Ejercicio8 {
    public static void ejecutar() {        
        Tarea tarea = new Tarea("Preparar informe");
        tarea.registrar(t -> System.out.println("Correo: tarea '" + t.getNombre() +
            "' cambio a " + t.getEstado()));
        tarea.registrar(t -> System.out.println("Estadisticas: registrar cambio de " +
            t.getNombre() + " a " + t.getEstado()));
        tarea.cambiarEstado("EN_PROGRESO");
        tarea.cambiarEstado("COMPLETADA");
    }
}
