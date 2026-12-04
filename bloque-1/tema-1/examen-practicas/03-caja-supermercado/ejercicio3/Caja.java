package ejercicio3;

public class Caja {
    int articulos = 0;

    public void cobrar() {
        articulos += 1;
    }

    public int getTotal() {
        return articulos;
    }
}
