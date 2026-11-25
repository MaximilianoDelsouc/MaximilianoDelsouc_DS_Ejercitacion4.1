package exercise10;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestorRiesgo {
    private final CopyOnWriteArrayList<ObservadorRegulatorio> observadores =
        new CopyOnWriteArrayList<>();

    public void registrar(ObservadorRegulatorio observador) {
        observadores.addIfAbsent(observador);
    }

    public void desregistrar(ObservadorRegulatorio observador) {
        observadores.remove(observador);
    }

    public synchronized AuditoriaInmutable cambiarPerfil(
            String cliente, String nivelAnterior, String nivelNuevo) {
        PerfilRiesgo perfil = new PerfilRiesgo(cliente, nivelAnterior, nivelNuevo);
        List<ResultadoNotificacion> resultados = new ArrayList<>();

        for (ObservadorRegulatorio observador : observadores) {
            try {
                observador.procesar(perfil);
                resultados.add(new ResultadoNotificacion(
                    observador.nombre(), true, "Procesado correctamente"));
            } catch (Exception excepcion) {
                resultados.add(new ResultadoNotificacion(
                    observador.nombre(), false, excepcion.getMessage()));
            }
        }
        return new AuditoriaInmutable(perfil, resultados);
    }
}
