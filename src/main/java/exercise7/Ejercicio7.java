package exercise7;

public class Ejercicio7 {
    public static void ejecutar() {        
        PortalNoticias portal = new PortalNoticias();
        ObservadorNoticia ana = n -> System.out.println("Ana recibe [" + n.categoria() + "] " + n.titulo());
        ObservadorNoticia luis = n -> System.out.println("Luis recibe [" + n.categoria() + "] " + n.titulo());
        portal.suscribir("Tecnologia", ana);
        portal.suscribir("Deportes", luis);
        portal.suscribir("Tecnologia", luis);
        portal.publicar(new Noticia("Tecnologia", "Nuevo procesador disponible"));
        portal.cancelar("Tecnologia", luis);
        portal.publicar(new Noticia("Tecnologia", "Actualizacion de seguridad"));
        portal.publicar(new Noticia("Economia", "Mercados cierran al alza"));
    }
}
