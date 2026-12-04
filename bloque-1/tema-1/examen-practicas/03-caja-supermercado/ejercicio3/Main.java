package ejercicio3;

public class Main {
    public static void main(String[] args) {
        Caja caja = new Caja();
        Thread a = new Thread(new Cajera(caja));
        Thread b = new Thread(new Cajera(caja));
        Thread c = new Thread(new Cajera(caja));
        Thread d = new Thread(new Cajera(caja));
        a.start();
        b.start();
        c.start();
        d.start();
        try {
            a.join();
            b.join();
            c.join();
            d.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Esperado: 8000 | real: " + caja.getTotal());

        CajaSynchronized caja2 = new CajaSynchronized();
        Thread a2 = new Thread(new Cajera(caja2));
        Thread b2 = new Thread(new Cajera(caja2));
        Thread c2 = new Thread(new Cajera(caja2));
        Thread d2 = new Thread(new Cajera(caja2));
        a2.start();
        b2.start();
        c2.start();
        d2.start();
        try {
            a2.join();
            b2.join();
            c2.join();
            d2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Esperado: 8000 | real: " + caja2.getTotal());

    }
}
