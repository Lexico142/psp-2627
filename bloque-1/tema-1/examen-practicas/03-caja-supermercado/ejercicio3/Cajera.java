package ejercicio3;

public class Cajera implements Runnable {
    Caja caja;
    public Cajera(Caja cajaCompartida) {
        this.caja = cajaCompartida;
    }

    @Override
    public void run() {
        for (int i = 0; i < 2000; i++) {
            caja.cobrar();
        }
    }

}
