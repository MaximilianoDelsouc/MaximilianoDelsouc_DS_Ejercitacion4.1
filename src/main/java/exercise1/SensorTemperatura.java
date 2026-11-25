package exercise1;

import java.util.concurrent.CopyOnWriteArrayList;

public class SensorTemperatura {
    private final CopyOnWriteArrayList<ObservadorTemperatura> observadores = new CopyOnWriteArrayList<>();
    private double temperatura;

    public void registrar(ObservadorTemperatura observador) {
        observadores.addIfAbsent(observador);
    }

    public void desvincular(ObservadorTemperatura observador) {
        observadores.remove(observador);
    }

    public void actualizarTemperatura(double temperatura) {
        this.temperatura = temperatura;
        for (ObservadorTemperatura observador : observadores) {
            observador.actualizar(temperatura);
        }
    }

    public double getTemperatura() {
        return temperatura;
    }
}
