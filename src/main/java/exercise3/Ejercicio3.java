package exercise3;

public class Ejercicio3 {
    public static void ejecutar() {        
        SistemaEmpleado sistema = new SistemaEmpleado();
        AuditorConsola consola = new AuditorConsola();
        ObservadorAuditoria archivo = mensaje ->
            System.out.println("[BITACORA ARCHIVO] " + mensaje);
        sistema.agregarObservador(consola);
        sistema.agregarObservador(archivo);
        sistema.modificarEmpleado("Ana Lopez", "Alta");
        sistema.quitarObservador(archivo);
        sistema.modificarEmpleado("Ana Lopez", "Modificacion");
    }
}
