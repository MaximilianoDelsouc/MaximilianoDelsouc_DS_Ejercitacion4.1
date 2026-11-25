package exercise10;

public interface ObservadorRegulatorio {
    String nombre();
    void procesar(PerfilRiesgo perfil) throws Exception;
}
