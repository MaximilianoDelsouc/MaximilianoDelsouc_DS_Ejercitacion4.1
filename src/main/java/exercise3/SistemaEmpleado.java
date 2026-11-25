package exercise3;

import java.util.ArrayList;
import java.util.List;

public class SistemaEmpleado {
    private final List<ObservadorAuditoria> observadores = new ArrayList<>();

    public synchronized void agregarObservador(ObservadorAuditoria observador) {
        observadores.add(observador);
    }

    public synchronized void quitarObservador(ObservadorAuditoria observador) {
        observadores.remove(observador);
    }

    public void modificarEmpleado(String nombre, String accion) {
        String mensaje = accion + " empleado: " + nombre;
        for (ObservadorAuditoria observador : snapshotObservadores()) {
            observador.registrarEvento(mensaje);
        }
    }

    private synchronized List<ObservadorAuditoria> snapshotObservadores() {
        return new ArrayList<>(observadores);
    }
}
