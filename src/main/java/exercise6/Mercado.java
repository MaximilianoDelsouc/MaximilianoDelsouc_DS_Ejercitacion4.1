package exercise6;

import java.util.concurrent.CopyOnWriteArrayList;

public class Mercado {
    private final String simbolo;
    private double precioAnterior;
    private final CopyOnWriteArrayList<ObservadorCotizacion> observadores = new CopyOnWriteArrayList<>();

    public Mercado(String simbolo, double precioInicial) {
        this.simbolo = simbolo;
        this.precioAnterior = precioInicial;
    }

    public void suscribir(ObservadorCotizacion observador) {
        observadores.addIfAbsent(observador);
    }

    public synchronized void actualizarPrecio(double nuevoPrecio) {
        double variacion = (nuevoPrecio - precioAnterior) / precioAnterior * 100.0;
        Cotizacion cotizacion = new Cotizacion(simbolo, nuevoPrecio, variacion);
        precioAnterior = nuevoPrecio;
        for (ObservadorCotizacion observador : observadores) {
            observador.recibir(cotizacion);
        }
    }
}
