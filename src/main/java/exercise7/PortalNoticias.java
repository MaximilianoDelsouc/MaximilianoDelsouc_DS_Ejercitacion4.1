package exercise7;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public class PortalNoticias {
    private final Map<String, Set<ObservadorNoticia>> suscripciones =
        new ConcurrentHashMap<>();

    public void suscribir(String categoria, ObservadorNoticia usuario) {
        suscripciones.computeIfAbsent(categoria,
            clave -> new CopyOnWriteArraySet<>()).add(usuario);
    }

    public void cancelar(String categoria, ObservadorNoticia usuario) {
        Set<ObservadorNoticia> usuarios = suscripciones.get(categoria);
        if (usuarios != null) {
            usuarios.remove(usuario);
        }
    }

    public void publicar(Noticia noticia) {
        Set<ObservadorNoticia> usuarios = suscripciones.get(noticia.categoria());
        if (usuarios != null) {
            for (ObservadorNoticia usuario : usuarios) {
                usuario.recibir(noticia);
            }
        }
    }
}
