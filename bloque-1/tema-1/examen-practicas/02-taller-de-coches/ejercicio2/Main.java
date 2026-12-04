package ejercicio2;

public class Main {
    public static void main(String[] args) {
        Chapa chapa = new Chapa("Chapa");
        Mecanico mecanico = new Mecanico("Mecánico");
        Pintura pintura = new Pintura("Pintura");

        chapa.start();
        mecanico.start();
        pintura.start();

        try {
            chapa.join();
            mecanico.join();
            pintura.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Taller cerrado");
    }
}
