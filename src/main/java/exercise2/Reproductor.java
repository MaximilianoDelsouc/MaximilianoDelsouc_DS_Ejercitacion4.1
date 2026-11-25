package exercise2;

import java.util.concurrent.CopyOnWriteArrayList;

public class Reproductor {
    private final CopyOnWriteArrayList<ObservadorReproductor> observadores = new CopyOnWriteArrayList<>();
    private String estado = "DETENIDO";
    private String titulo = "";

    public void registrar(ObservadorReproductor observador) {
        observadores.addIfAbsent(observador);
    }

    public void cambiarEstado(String estado, String titulo) {
        this.estado = estado;
        this.titulo = titulo;
        notificar();
    }

    private void notificar() {
        for (ObservadorReproductor observador : observadores) {
            observador.actualizar(estado, titulo);
        }
    }
}
