package exercise10;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AuditoriaInmutable {
    private final PerfilRiesgo perfil;
    private final Instant fecha;
    private final List<ResultadoNotificacion> resultados;

    public AuditoriaInmutable(PerfilRiesgo perfil,
                              List<ResultadoNotificacion> resultados) {
        this.perfil = perfil;
        this.fecha = Instant.now();
        this.resultados = Collections.unmodifiableList(new ArrayList<>(resultados));
    }

    public void mostrar() {
        System.out.println("Auditoria " + fecha + " - " + perfil.cliente() +
            ": " + perfil.nivelAnterior() + " -> " + perfil.nivelNuevo());
        for (ResultadoNotificacion resultado : resultados) {
            System.out.println("  " + resultado);
        }
    }
}
