package ejercicio4;

public class Semaforo {
    boolean esVerde = false;

    public synchronized void esperarVerde() throws InterruptedException {
        while (!esVerde) {
            System.out.println("Esperando al verde...");
            wait();
        }
        System.out.println("Saliendo...");
    }
    public synchronized void verdeConNotify(){
        System.out.println("Poniendo en verde solo a uno");
        esVerde = true;
        notify();
    }

    public synchronized void verdeConNotifyAll(){
        System.out.println("Poniendo en verde a todos");
        esVerde = true;
        notifyAll();
    }

    public synchronized void liberarRestantes(){
        System.out.println("Liberando a todos los hilos que estaban esperando");
        notifyAll();
    }
}
