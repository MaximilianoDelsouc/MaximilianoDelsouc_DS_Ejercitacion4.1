package exercise1;

public class Ejercicio1 {
    public static void ejecutar() {        
        SensorTemperatura sensor = new SensorTemperatura();
        ObservadorTemperatura recibidor1 = t -> System.out.println("Pantalla Hall: " + t + " C");
        ObservadorTemperatura recibidor2 = t -> System.out.println("Pantalla Laboratorio: " + t + " C");
        sensor.registrar(recibidor1);
        sensor.registrar(recibidor2);
        sensor.actualizarTemperatura(24.5);
        sensor.desvincular(recibidor1);
        sensor.actualizarTemperatura(22.1);
    }
}
