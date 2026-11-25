package exercise3;

public class AuditorConsola implements ObservadorAuditoria {
    @Override
    public void registrarEvento(String mensaje) {
        System.out.println("[AUDITORIA CONSOLA] " + mensaje);
    }
}
