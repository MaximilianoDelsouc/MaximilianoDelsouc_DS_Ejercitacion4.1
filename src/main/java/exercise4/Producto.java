package exercise4;

import java.util.concurrent.CopyOnWriteArrayList;

public class Producto {
    private final String nombre;
    private final int umbral;
    private int stock;
    private final CopyOnWriteArrayList<ObservadorStock> observadores = new CopyOnWriteArrayList<>();

    public Producto(String nombre, int stock, int umbral) {
        this.nombre = nombre;
        this.stock = Math.max(0, stock);
        this.umbral = umbral;
    }

    public void registrar(ObservadorStock observador) {
        observadores.addIfAbsent(observador);
    }

    public boolean vender(int unidades) {
        if (unidades <= 0 || unidades > stock) {
            return false;
        }
        stock -= unidades;
        if (stock < umbral) {
            for (ObservadorStock observador : observadores) {
                observador.stockBajo(nombre, stock);
            }
        }
        return true;
    }

    public int getStock() {
        return stock;
    }
}
