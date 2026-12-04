package ejercicio4;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Semaforo semaforo = new Semaforo();
        Thread coche1 = new Thread(new Coche(semaforo));
        Thread coche2 = new Thread(new Coche(semaforo));
        Thread coche3 = new Thread(new Coche(semaforo));
        Thread operario = new Thread(new Operario(semaforo, false));
        coche1.start();
        coche2.start();
        coche3.start();
        operario.start();
        coche1.join();
        coche2.join();
        coche3.join();
        operario.join();

        System.out.println("====================");

        Semaforo semaforo2 = new Semaforo();
        Thread acoche1 = new Thread(new Coche(semaforo2));
        Thread acoche2 = new Thread(new Coche(semaforo2));
        Thread acoche3 = new Thread(new Coche(semaforo2));
        Thread aoperario = new Thread(new Operario(semaforo2, true));
        acoche1.start();
        acoche2.start();
        acoche3.start();
        aoperario.start();
        acoche1.join();
        acoche2.join();
        acoche3.join();
        aoperario.join();
    }
}
