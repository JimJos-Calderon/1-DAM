package cadenas;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

public class volteaArray {
    static int[] pako;

    public static void genereaArray(int pos, int inferior, int superior) {
        pako = new int[pos];
        Random random = new Random();
        for (int i = 0; i < pos; i++) {
            pako[i] = inferior + random.nextInt(superior + 1);
        }
    }

    public static void voltearArray() {
        int[] doble = new int[pako.length];
        for (int j = doble.length - 1, k = 0; j >= 0; j--, k++)
            doble[k] = pako[j];

        pako = doble;

    }

    public static int[] invertirArray(int[] array) {
        return IntStream.range(0, array.length)
                .map(i -> array[array.length - 1 - i])
                .toArray();
    }

    public static void main(String[] args) {
        genereaArray(11, 1, 100);
        System.out.println(Arrays.toString(pako));
        voltearArray();
        System.out.println(Arrays.toString(pako));

    }// main

}
