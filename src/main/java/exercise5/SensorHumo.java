package exercise5;

import java.util.concurrent.CopyOnWriteArrayList;

public class SensorHumo {
    private final String ubicacion;
    private final CopyOnWriteArrayList<ObservadorHumo> observadores = new CopyOnWriteArrayList<>();

    public SensorHumo(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void suscribir(ObservadorHumo observador) {
        observadores.addIfAbsent(observador);
    }

    public void detectar() {
        for (ObservadorHumo observador : observadores) {
            observador.detectarHumo(ubicacion);
        }
    }
}
