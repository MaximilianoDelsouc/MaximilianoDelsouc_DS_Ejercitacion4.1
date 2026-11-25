package exercise9;

public class Ejercicio9 {
    public static void ejecutar() {        
        BusEventos bus = new BusEventos();
        bus.registrar("UsuarioRegistrado",
            evento -> System.out.println("Servicio correo: " + evento.payload()));
        bus.registrar("UsuarioRegistrado",
            evento -> System.out.println("Servicio auditoria: usuario registrado"));
        bus.registrar("PagoAprobado",
            evento -> System.out.println("Servicio facturacion: pago " + evento.payload()));
        bus.registrar("PagoAprobado", evento -> {
            throw new RuntimeException("simulacion de fallo");
        });
        bus.publicar(new Evento("UsuarioRegistrado", "cliente-42"));
        bus.publicar(new Evento("PagoAprobado", "PAGO-900"));
    }
}
