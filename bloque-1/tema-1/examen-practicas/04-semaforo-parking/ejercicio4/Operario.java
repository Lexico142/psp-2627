package ejercicio4;

public class Operario implements Runnable{
    Semaforo semaforo;
    boolean aTodos;

    public Operario(Semaforo semaforo, boolean aTodos) {
        this.semaforo = semaforo;
        this.aTodos = aTodos;
    }

    @Override
    public void run() {
        if (aTodos) {
            semaforo.verdeConNotifyAll();
        } else {
            semaforo.verdeConNotify();
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            semaforo.liberarRestantes();
        }
    }
}
