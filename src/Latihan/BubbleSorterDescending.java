package Latihan;

public class BubbleSorterDescending {

    int[] L = {25, 27, 10, 8, 76, 21};

    int totalPerbandingan = 0;
    int totalPenukaran = 0;

    void tampilArray() {
        for (int val : L) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    void bubbleSortDescending() {
        int i, j, Max = 6, temp;

        System.out.println("--- Proses Bubble Sort Descending ---");
        System.out.print("Data Awal: ");
        tampilArray();
        System.out.println("-------------------------------------");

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

            System.out.print("Hasil Langkah " + (i + 1) + ": ");
            tampilArray();
        }

        System.out.println("\n--- Hasil Akhir Bubble Sort ---");
        System.out.print("Data Terurut: ");
        tampilArray();

        System.out.println("\n--- Statistik ---");
        System.out.println("Total Perbandingan: " + totalPerbandingan);
        System.out.println("Total Penukaran (Swap): " + totalPenukaran);
    }

    public static void main(String[] args) {
        BubbleSorterDescending sorter = new BubbleSorterDescending();
        sorter.bubbleSortDescending();
    }
}