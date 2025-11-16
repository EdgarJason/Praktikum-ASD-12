package Latihan;

public class InsertionSorterDescending {

    int[] L = new int[7];

    int totalPerbandingan = 0;
    int totalPergeseran = 0;

    void tampilArray() {
        for (int i = 1; i <= 6; i++) {
            System.out.print(L[i] + " ");
        }
        System.out.println();
    }

    void insertionSortDescending() {
        int k, temp, j;
        L[1] = 29; L[2] = 27; L[3] = 10; L[4] = 8; L[5] = 76; L[6] = 21;

        System.out.println("--- Proses Insertion Sort Descending ---");
        System.out.print("Data Awal: ");
        tampilArray();
        System.out.println("----------------------------------------");

        for (k = 2; k <= 6; k++) {
            temp = L[k];
            j = k - 1;

            totalPergeseran++;

            while (j > 0) {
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

            System.out.print("Langkah " + (k - 1) + " (Hasil): ");
            tampilArray();
        }

        System.out.println("\n--- Hasil Akhir Insertion Sort ---");
        System.out.print("Data Terurut: ");
        tampilArray();

        System.out.println("\n--- Statistik ---");
        System.out.println("Total Perbandingan (Data): " + totalPerbandingan);
        System.out.println("Total Pergerakan Data (Shift + Insert): " + totalPergeseran);
    }

    public static void main(String[] args) {
        InsertionSorterDescending sorter = new InsertionSorterDescending();
        sorter.insertionSortDescending();
    }
}