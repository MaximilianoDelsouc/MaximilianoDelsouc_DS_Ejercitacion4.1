package exercise8;

import java.util.concurrent.CopyOnWriteArrayList;

public class Tarea {
    private final String nombre;
    private String estado;
    private final CopyOnWriteArrayList<ObservadorTarea> observadores = new CopyOnWriteArrayList<>();

    public Tarea(String nombre) {
        this.nombre = nombre;
        this.estado = "PENDIENTE";
    }

    public void registrar(ObservadorTarea observador) {
        observadores.addIfAbsent(observador);
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        for (ObservadorTarea observador : observadores) {
            observador.tareaActualizada(this);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getEstado() {
        return estado;
    }
}
