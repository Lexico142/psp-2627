package ejercicio2;

public class Chapa extends Thread{
    public Chapa(String nombre) {
        super(nombre);
    }
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[" + getName() + "] chapando coche " + i);
            try {
                Thread.sleep(Randomizador.getRandom());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("[" + getName() + "] fin");
    }}
