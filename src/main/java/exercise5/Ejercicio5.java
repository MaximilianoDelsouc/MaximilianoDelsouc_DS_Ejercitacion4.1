package exercise5;

public class Ejercicio5 {
    public static void ejecutar() {        
        SensorHumo sensor = new SensorHumo("Planta 3 - Oficina 12");
        sensor.suscribir(ubicacion -> System.out.println("Central de alarmas activada en " + ubicacion));
        sensor.suscribir(ubicacion -> System.out.println("Rociadores activados en " + ubicacion));
        sensor.suscribir(ubicacion -> System.out.println("Conserjeria informada: " + ubicacion));
        sensor.detectar();
    }
}
