package ejercicio3;

public class CajaSynchronized extends Caja {
    @Override
    public synchronized void cobrar() {
        articulos += 1;
    }

    @Override
    public synchronized int getTotal() {
        return articulos;
    }
}


