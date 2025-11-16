package Tugas1;

import java.util.Arrays;
import java.util.Random;

public class Tugas1 {

    public static int[] buatDataAcak(int n) {
        int[] data = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            data[i] = rand.nextInt(1000);
        }
        return data;
    }

    public static void jalankanBubbleSort(int[] data) {
        int[] L = Arrays.copyOf(data, data.length);
        int totalPerbandingan = 0;
        int totalPenukaran = 0;
        int i, j, Max = L.length, temp;

        for (i = 0; i < Max - 1; i++) {
            for (j = Max - 1; j > i; j--) {
                totalPerbandingan++;
                if (L[j - 1] < L[j]) {
                    temp = L[j];
                    L[j] = L[j - 1];
                    L[j - 1] = temp;
                    totalPenukaran++;
                }
            }
        }

        System.out.println("--- Bubble Sort (50 Data) ---");
        System.out.println("Total Perbandingan: " + totalPerbandingan);
        System.out.println("Total Penukaran (Swap): " + totalPenukaran);
    }

    public static void jalankanInsertionSort(int[] data) {
        int[] L = Arrays.copyOf(data, data.length);
        int totalPerbandingan = 0;
        int totalPergeseran = 0;
        int k, temp, j;
        int n = L.length;

        for (k = 1; k < n; k++) {
            temp = L[k];
            j = k - 1;

            totalPergeseran++;

            while (j >= 0) {
                totalPerbandingan++;

                if (temp > L[j]) {
                    L[j + 1] = L[j];
                    totalPergeseran++;
                    j--;
                } else {
                    break;
                }
            }
            L[j + 1] = temp;
        }

        System.out.println("--- Insertion Sort (50 Data) ---");
        System.out.println("Total Perbandingan (Data): " + totalPerbandingan);
        System.out.println("Total Pergerakan Data (Shift + Insert): " + totalPergeseran);
    }

    public static void main(String[] args) {
        int n = 50;
        int[] dataAsli = buatDataAcak(n);

        System.out.println("Mengurutkan " + n + " data acak yang identik...");
        System.out.println("--------------------------------------------");

        jalankanBubbleSort(dataAsli);

        System.out.println();

        jalankanInsertionSort(dataAsli);
    }
}