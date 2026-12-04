package ejercicio2;

import java.util.Random;

public class Randomizador {
    public static int getRandom(){
        Random rand = new Random();
        int min = 500;
        int max = 1000;
        return rand.nextInt((max - min) + 1) + min;
    }

}
