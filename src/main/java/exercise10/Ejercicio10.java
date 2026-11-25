package exercise10;

public class Ejercicio10 {
    public static void ejecutar() {        
        GestorRiesgo gestor = new GestorRiesgo();
        gestor.registrar(new ObservadorRegulatorio() {
            @Override
            public String nombre() {
                return "Cumplimiento legal";
            }

            @Override
            public void procesar(PerfilRiesgo perfil) {
                System.out.println("Cumplimiento: revisando perfil de " + perfil.cliente());
            }
        });
        gestor.registrar(new ObservadorRegulatorio() {
            @Override
            public String nombre() {
                return "Prevencion AML";
            }

            @Override
            public void procesar(PerfilRiesgo perfil) {
                System.out.println("AML: actualizando controles de " + perfil.cliente());
            }
        });
        gestor.registrar(new ObservadorRegulatorio() {
            @Override
            public String nombre() {
                return "Reportes regulatorios";
            }

            @Override
            public void procesar(PerfilRiesgo perfil) throws Exception {
                throw new Exception("Servicio temporalmente no disponible");
            }
        });

        AuditoriaInmutable auditoria =
            gestor.cambiarPerfil("Cliente Internacional 7", "MEDIO", "ALTO");
        auditoria.mostrar();
    }
}
