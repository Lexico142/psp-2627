package ejercicio4;

public class Coche implements Runnable{
    Semaforo semaforo;

    public Coche(Semaforo semaforo) {
        this.semaforo = semaforo;
    }

    @Override
    public void run() {
        try {
            semaforo.esperarVerde();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
