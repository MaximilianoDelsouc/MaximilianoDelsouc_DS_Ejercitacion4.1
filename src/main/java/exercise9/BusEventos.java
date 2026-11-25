package exercise9;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public class BusEventos {
    private final Map<String, Set<ObservadorEvento>> observadores =
        new ConcurrentHashMap<>();

    public void registrar(String tipo, ObservadorEvento observador) {
        observadores.computeIfAbsent(tipo, clave -> new CopyOnWriteArraySet<>())
            .add(observador);
    }

    public void cancelar(String tipo, ObservadorEvento observador) {
        Set<ObservadorEvento> conjunto = observadores.get(tipo);
        if (conjunto != null) {
            conjunto.remove(observador);
        }
    }

    public void publicar(Evento evento) {
        Set<ObservadorEvento> conjunto = observadores.get(evento.tipo());
        if (conjunto == null) {
            return;
        }
        for (ObservadorEvento observador : conjunto) {
            try {
                observador.procesar(evento);
            } catch (Exception excepcion) {
                System.out.println("Error en observador de " + evento.tipo() +
                    ": " + excepcion.getMessage());
            }
        }
    }
}
