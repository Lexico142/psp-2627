    package ejercicio5;

    import com.sun.security.jgss.GSSUtil;

    public class MainParalelo {
        static void main() throws InterruptedException {
            int[] array = new int[100];
            int[] array2 = new int[100];
            int[] array3 = new int[100];
            int[] array4 = new int[100];
            int[] array5 = new int[100];
            int[] array6 = new int[100];

            Thread t1 = new Thread(new Trabajador(100, array));
            Thread t2 = new Thread(new Trabajador(100, array2));
            Thread t3 = new Thread(new Trabajador(100, array3));
            Thread t4 = new Thread(new Trabajador(100, array4));
            Thread t5 = new Thread(new Trabajador(100, array5));
            Thread t6 = new Thread(new Trabajador(100, array6));

            t1.start();
            t2.start();
            t3.start();
            t4.start();
            t5.start();
            t6.start();

            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
            t6.join();

            int total = 0;
            total += sumarArray(array);
            total += sumarArray(array2);
            total += sumarArray(array3);
            total += sumarArray(array4);
            total += sumarArray(array5);
            total += sumarArray(array6);


            System.out.println(total);

        

        }
        public static int sumarArray (int[] array){
            int suma = 0;
            for (int i = 0; i < array.length; i++) {
                suma += array[i];
            }
            return suma;
        }
    }

    class Trabajador implements Runnable {
        int iteraciones;
        int[] array;

        public Trabajador(int iteraciones, int[] array) {
            this.iteraciones = iteraciones;
            this.array = array;
        }

        @Override
        public void run() {
            for (int i = 0; i < iteraciones; i++) {
                array[i] = 1;
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

