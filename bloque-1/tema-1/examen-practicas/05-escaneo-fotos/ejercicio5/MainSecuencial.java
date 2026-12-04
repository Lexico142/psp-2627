package ejercicio5;

public class MainSecuencial {
    public static void main(String[] args) throws InterruptedException {
        Long tiempoActual = System.currentTimeMillis();
        for (int i = 0; i < 600; i++) {
            if (i % 100 == 0) {
                {
                    System.out.println("Escaneando foto " + i);
                }
            }
            Thread.sleep(20);

        }
        System.out.println("Tiempo total: " + (System.currentTimeMillis() - tiempoActual) + " ms");
    }
}
